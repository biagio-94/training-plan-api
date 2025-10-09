-- Extensions
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- ============================
-- ENUM TYPES
-- ============================
CREATE TYPE training_plan_status AS ENUM ('draft', 'active', 'published', 'archived');
CREATE TYPE macro_cycle_focus AS ENUM ('forza', 'ipertrofia', 'resistenza', 'mobilita', 'recupero', 'personalizzato');
CREATE TYPE exercise_difficulty AS ENUM ('beginner', 'intermediate', 'advanced');

-- ============================
-- UTIL: timestamp trigger for updated_at
-- ============================
CREATE OR REPLACE FUNCTION set_updated_at_column()
RETURNS TRIGGER AS $$
BEGIN
  NEW.updated_at = NOW();
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- ============================
-- TRAINING PLANS
-- ============================
CREATE TABLE training_plans (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    customer_id UUID NOT NULL,
    trainer_id UUID NOT NULL,
    name TEXT NOT NULL,
    description TEXT,
    notes TEXT,
    total_microcycles INTEGER NOT NULL CHECK (total_microcycles > 0),
    microcycle_duration_days INTEGER NOT NULL CHECK (microcycle_duration_days > 0),
    days_per_microcycle INTEGER NOT NULL CHECK (days_per_microcycle > 0),
    start_date DATE NOT NULL,
    end_date DATE,
    status training_plan_status NOT NULL DEFAULT 'draft',
    version INTEGER NOT NULL DEFAULT 1, -- incremento ad ogni publish/salvataggio importante
    created_by UUID, -- optional audit
    updated_by UUID, -- optional audit
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_training_plans_updated
BEFORE UPDATE ON training_plans
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_training_plans_customer ON training_plans (customer_id);
CREATE INDEX idx_training_plans_trainer ON training_plans (trainer_id);
CREATE INDEX idx_training_plans_status ON training_plans (status);

-- ============================
-- MACRO CYCLES (MESOCICLI / FASI)
-- ============================
CREATE TABLE macro_cycles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    name TEXT NOT NULL,
    focus macro_cycle_focus NOT NULL,
    start_microcycle INTEGER NOT NULL CHECK (start_microcycle >= 1),
    end_microcycle INTEGER NOT NULL CHECK (end_microcycle >= start_microcycle),
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_macro_cycles_updated
BEFORE UPDATE ON macro_cycles
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_macro_cycles_plan ON macro_cycles (training_plan_id);
CREATE INDEX idx_macro_cycles_plan_range ON macro_cycles (training_plan_id, start_microcycle, end_microcycle);

-- Trigger function to validate macro cycle ranges and non-overlap
CREATE OR REPLACE FUNCTION validate_macro_cycles()
RETURNS TRIGGER AS $$
DECLARE
  tp_total INTEGER;
  overlap_count INTEGER;
BEGIN
  -- Fetch plan total_microcycles
  SELECT total_microcycles INTO tp_total FROM training_plans WHERE id = NEW.training_plan_id;
  IF tp_total IS NULL THEN
    RAISE EXCEPTION 'Training plan % not found', NEW.training_plan_id;
  END IF;

  IF NEW.start_microcycle < 1 OR NEW.end_microcycle > tp_total THEN
    RAISE EXCEPTION 'Macro cycle range must be within 1..% (got %..%)',
      tp_total, NEW.start_microcycle, NEW.end_microcycle;
  END IF;

  -- Check overlap with other macro_cycles of same plan (exclude self on update)
  SELECT COUNT(*) INTO overlap_count
  FROM macro_cycles
  WHERE training_plan_id = NEW.training_plan_id
    AND id <> COALESCE(NEW.id, '00000000-0000-0000-0000-000000000000'::uuid)
    AND NOT (NEW.end_microcycle < start_microcycle OR NEW.start_microcycle > end_microcycle);

  IF overlap_count > 0 THEN
    RAISE EXCEPTION 'Macro cycle overlaps with existing macro cycles for the same training plan';
  END IF;

  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_validate_macro_cycles
BEFORE INSERT OR UPDATE ON macro_cycles
FOR EACH ROW EXECUTE FUNCTION validate_macro_cycles();

-- ============================
-- MICROCYCLES (explicit units)
-- ============================
CREATE TABLE microcycles (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    microcycle_index INTEGER NOT NULL, -- 1..total_microcycles
    macro_cycle_id UUID REFERENCES macro_cycles(id) ON DELETE SET NULL,
    start_date DATE, -- optional: calcolata dall'app o inserita
    end_date DATE,
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (training_plan_id, microcycle_index),
    CHECK (microcycle_index >= 1)
);

CREATE TRIGGER trg_microcycles_updated
BEFORE UPDATE ON microcycles
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

-- trigger to ensure microcycle_index <= training_plan.total_microcycles
CREATE OR REPLACE FUNCTION validate_microcycle_index()
RETURNS TRIGGER AS $$
DECLARE
  tp_total INTEGER;
BEGIN
  SELECT total_microcycles INTO tp_total FROM training_plans WHERE id = NEW.training_plan_id;
  IF tp_total IS NULL THEN
    RAISE EXCEPTION 'Training plan % not found', NEW.training_plan_id;
  END IF;
  IF NEW.microcycle_index > tp_total THEN
    RAISE EXCEPTION 'microcycle_index (%) cannot be greater than training_plan.total_microcycles (%)', NEW.microcycle_index, tp_total;
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_validate_microcycle_index
BEFORE INSERT OR UPDATE ON microcycles
FOR EACH ROW EXECUTE FUNCTION validate_microcycle_index();

CREATE INDEX idx_microcycles_plan ON microcycles (training_plan_id, microcycle_index);
CREATE INDEX idx_microcycles_macro ON microcycles (macro_cycle_id);

-- ============================
-- WORKOUT TEMPLATES (reusable per plan / macro)
-- ============================
CREATE TABLE workout_templates (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    macro_cycle_id UUID REFERENCES macro_cycles(id) ON DELETE SET NULL,
    name TEXT NOT NULL,
    day_index INTEGER NOT NULL, -- giorno relativo dentro il microciclo (1..days_per_microcycle)
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (training_plan_id, macro_cycle_id, day_index)
);

CREATE TRIGGER trg_wt_updated
BEFORE UPDATE ON workout_templates
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_workout_templates_plan ON workout_templates (training_plan_id);
CREATE INDEX idx_workout_templates_macro ON workout_templates (macro_cycle_id);

-- ============================
-- WORKOUT INSTANCES (template applied to specific microcycle)
-- ============================
CREATE TABLE workout_instances (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    template_id UUID NOT NULL REFERENCES workout_templates(id) ON DELETE CASCADE,
    microcycle_id UUID NOT NULL REFERENCES microcycles(id) ON DELETE CASCADE,
    scheduled_date DATE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (template_id, microcycle_id)
);

CREATE TRIGGER trg_wi_updated
BEFORE UPDATE ON workout_instances
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_workout_instances_microcycle ON workout_instances (microcycle_id);
CREATE INDEX idx_workout_instances_template ON workout_instances (template_id);

-- ============================
-- EXERCISE LIBRARY
-- Recommendation: convert to UUID if possible (below uses UUID)
-- ============================
CREATE TABLE exercises (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(), -- if you need external ids, add external_id TEXT
    external_id TEXT, -- optional: id from external provider (keeps compatibility)
    name TEXT NOT NULL,
    description TEXT,
    primary_muscles TEXT[],
    secondary_muscles TEXT[],
    muscle_distribution JSONB, -- { "pectorals": 70, "triceps": 30 }
    equipment TEXT[],
    difficulty exercise_difficulty,
    tags TEXT[],
    average_rep_time NUMERIC(10,2),
    estimated_minutes NUMERIC(10,2),
    progression_data JSONB,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_exercises_updated
BEFORE UPDATE ON exercises
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_exercises_tags ON exercises USING gin (tags);
CREATE INDEX idx_exercises_primary_muscle ON exercises USING gin (primary_muscles);
CREATE INDEX idx_exercises_equipment ON exercises USING gin (equipment);

-- ============================
-- CONFIGURED EXERCISES (user presets)
-- ============================
CREATE TABLE configured_exercises (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL,
    base_exercise_id UUID NOT NULL REFERENCES exercises(id) ON DELETE RESTRICT,
    name TEXT NOT NULL,
    sets INTEGER,
    reps TEXT,
    tempo TEXT,
    rpe NUMERIC(4,2),
    notes TEXT,
    progression_data JSONB,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_configured_exercises_updated
BEFORE UPDATE ON configured_exercises
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_configured_exercises_user ON configured_exercises (user_id);
CREATE INDEX idx_configured_exercises_base ON configured_exercises (base_exercise_id);

-- ============================
-- WORKOUT TEMPLATE EXERCISES
-- ============================
CREATE TABLE workout_template_exercises (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    workout_template_id UUID NOT NULL REFERENCES workout_templates(id) ON DELETE CASCADE,
    exercise_id UUID NOT NULL REFERENCES exercises(id),
    configured_exercise_id UUID REFERENCES configured_exercises(id) ON DELETE SET NULL,
    position INTEGER NOT NULL,
    sets INTEGER,
    reps TEXT,
    tempo TEXT,
    progressions JSONB, -- regole di alto livello
    notes TEXT,
    estimated_minutes NUMERIC(10,2),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_wte_updated
BEFORE UPDATE ON workout_template_exercises
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_wt_exercises_template ON workout_template_exercises (workout_template_id);

-- ============================
-- WORKOUT INSTANCE EXERCISES (materialized)
-- ============================
CREATE TABLE workout_instance_exercises (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    workout_instance_id UUID NOT NULL REFERENCES workout_instances(id) ON DELETE CASCADE,
    workout_template_exercise_id UUID REFERENCES workout_template_exercises(id) ON DELETE SET NULL,
    exercise_id UUID NOT NULL REFERENCES exercises(id),
    position INTEGER NOT NULL,
    sets INTEGER,
    reps TEXT,
    tempo TEXT,
    estimated_minutes NUMERIC(10,2),
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_wie_updated
BEFORE UPDATE ON workout_instance_exercises
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_wi_exercises_instance ON workout_instance_exercises (workout_instance_id);

-- ============================
-- PROGRESSION TYPES
-- ============================
CREATE TABLE progression_types (
    id TEXT PRIMARY KEY,
    code TEXT NOT NULL UNIQUE,
    title TEXT NOT NULL,
    description TEXT,
    default_params JSONB
);

-- ============================
-- PROGRESSION RULES (POLYMORPHIC TARGET)
-- - target_table: 'workout_template_exercises', 'configured_exercises', 'workout_instance_exercises', ...
-- - target_id typed TEXT to accomodate uuid or other IDs; app enforces integrity
-- ============================
CREATE TABLE progression_rules (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    owner_user_id UUID, -- optional
    target_table TEXT NOT NULL,
    target_id TEXT NOT NULL,
    progression_type_id TEXT REFERENCES progression_types(id),
    params JSONB,
    start_microcycle INTEGER NOT NULL DEFAULT 1,
    duration_microcycles INTEGER,
    max_applications INTEGER,
    conditions JSONB,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_progression_rules_updated
BEFORE UPDATE ON progression_rules
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_progression_rules_owner ON progression_rules (owner_user_id);
CREATE INDEX idx_progression_rules_target ON progression_rules (target_table, target_id);

-- ============================
-- USER SETTINGS
-- ============================
CREATE TABLE user_settings (
    user_id UUID PRIMARY KEY,
    session_limit_minutes INTEGER,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_user_settings_updated
BEFORE UPDATE ON user_settings
FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

-- ============================
-- TRAINING PLAN VERSIONS (history)
-- - store snapshot JSON + metadata at publish/completion
-- ============================
CREATE TABLE training_plan_versions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    version INTEGER NOT NULL,
    snapshot JSONB NOT NULL, -- full plan snapshot (workouts, progressions, microcycles, etc)
    created_by UUID,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_tp_versions_plan ON training_plan_versions (training_plan_id);

-- ============================
-- MICROCYCLE ESTIMATES (caching delle stime per preview & timeline)
-- ============================
CREATE TABLE microcycle_estimates (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    microcycle_index INTEGER NOT NULL,
    estimated_minutes NUMERIC(10,2) NOT NULL DEFAULT 0,
    details JSONB, -- breakdown per exercise/workout
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (training_plan_id, microcycle_index)
);

CREATE INDEX idx_microcycle_estimates_plan ON microcycle_estimates (training_plan_id, microcycle_index);

-- ============================
-- Useful partial/functional indexes for active plans and fast preview
-- ============================
CREATE INDEX idx_training_plans_active_start ON training_plans (start_date) WHERE status IN ('draft','active','published');

-- end of DDL
