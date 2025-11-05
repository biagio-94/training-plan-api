-- Abilita gen_random_uuid()
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- ============================
-- ENUMS (mantenuti)
-- ============================
CREATE TYPE training_plan_status AS ENUM ('draft', 'active', 'published', 'archived');
CREATE TYPE mesocycle_focus AS ENUM ('forza', 'ipertrofia', 'resistenza', 'mobilita', 'recupero', 'personalizzato');
CREATE TYPE exercise_difficulty AS ENUM ('beginner', 'intermediate', 'advanced');

-- ============================
-- UTIL: trigger per updated_at
-- ============================
CREATE OR REPLACE FUNCTION set_updated_at_column() RETURNS TRIGGER AS $$
BEGIN
  NEW.updated_at = NOW();
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- ============================
-- TRAINING PLANS (core)
-- ============================
CREATE TABLE training_plans (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  customer_id UUID NOT NULL,
  trainer_id UUID NOT NULL,
  name TEXT NOT NULL,
  description TEXT,
  total_microcycles INTEGER NOT NULL CHECK (total_microcycles > 0),
  days_per_microcycle INTEGER NOT NULL CHECK (days_per_microcycle > 0),
  start_date DATE NOT NULL,
  end_date DATE,
  status training_plan_status NOT NULL DEFAULT 'draft',
  version INTEGER NOT NULL DEFAULT 1,
  created_by UUID,
  updated_by UUID,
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
-- MESOCYCLES (fasi)
-- ============================
CREATE TABLE mesocycles (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
  name TEXT NOT NULL,
  focus mesocycle_focus NOT NULL,
  start_microcycle INTEGER NOT NULL CHECK (start_microcycle >= 1),
  end_microcycle INTEGER NOT NULL CHECK (end_microcycle >= start_microcycle),
  notes TEXT,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE TRIGGER trg_mesocycles_updated
  BEFORE UPDATE ON mesocycles
  FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_mesocycles_plan ON mesocycles (training_plan_id);
CREATE INDEX idx_mesocycles_plan_range ON mesocycles (training_plan_id, start_microcycle, end_microcycle);

-- Validazione range e non-overlap dei mesocicli per lo stesso piano
CREATE OR REPLACE FUNCTION validate_mesocycles() RETURNS TRIGGER AS $$
DECLARE
  tp_total INTEGER;
  overlap_count INTEGER;
  self_id UUID := COALESCE(NEW.id, '00000000-0000-0000-0000-000000000000'::uuid);
BEGIN
  SELECT total_microcycles INTO tp_total FROM training_plans WHERE id = NEW.training_plan_id;
  IF tp_total IS NULL THEN
    RAISE EXCEPTION 'Training plan % not found', NEW.training_plan_id;
  END IF;

  IF NEW.start_microcycle < 1 OR NEW.end_microcycle > tp_total THEN
    RAISE EXCEPTION 'mesocycle range must be within 1..% (got %..%)', tp_total, NEW.start_microcycle, NEW.end_microcycle;
  END IF;

  SELECT COUNT(*) INTO overlap_count
  FROM mesocycles
  WHERE training_plan_id = NEW.training_plan_id
    AND id <> self_id
    AND NOT (NEW.end_microcycle < start_microcycle OR NEW.start_microcycle > end_microcycle);

  IF overlap_count > 0 THEN
    RAISE EXCEPTION 'mesocycle overlaps with existing mesocycles for the same training plan';
  END IF;

  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_validate_mesocycles
  BEFORE INSERT OR UPDATE ON mesocycles
  FOR EACH ROW EXECUTE FUNCTION validate_mesocycles();

-- ============================
-- MICROCYCLES (unità esplicite)
-- ============================
CREATE TABLE microcycles (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
  microcycle_index INTEGER NOT NULL CHECK (microcycle_index >= 1),
  mesocycle_id UUID REFERENCES mesocycles(id) ON DELETE SET NULL,
  start_date DATE,
  end_date DATE,
  notes TEXT,
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  UNIQUE (training_plan_id, microcycle_index)
);
CREATE TRIGGER trg_microcycles_updated
  BEFORE UPDATE ON microcycles
  FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

-- Assicura che microcycle_index <= training_plan.total_microcycles
CREATE OR REPLACE FUNCTION validate_microcycle_index() RETURNS TRIGGER AS $$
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
CREATE INDEX idx_microcycles_meso ON microcycles (mesocycle_id);

-- ============================
-- WORKOUTS (associati ai microcicli)
-- ============================
CREATE TABLE workouts (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
  microcycle_id UUID NOT NULL REFERENCES microcycles(id) ON DELETE CASCADE,
  name TEXT NOT NULL,
  description TEXT,
  day_index INTEGER, -- giorno relativo nel microciclo (opzionale)
  scheduled_date DATE, -- opzionale calcolata/inserita
  estimated_minutes NUMERIC(10,2),
  created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
  updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);
CREATE TRIGGER trg_workouts_updated
  BEFORE UPDATE ON workouts
  FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

CREATE INDEX idx_workouts_microcycle ON workouts (microcycle_id);
CREATE INDEX idx_workouts_plan ON workouts (training_plan_id);

-- ============================
-- EXERCISES (library, snella)
-- ============================
CREATE TABLE exercises (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  external_id TEXT,
  name TEXT NOT NULL,
  description TEXT,
  primary_muscles TEXT[],
  secondary_muscles TEXT[],
  equipment TEXT[],
  difficulty exercise_difficulty,
  average_rep_time numeric(38,2),
  tags TEXT[],
  estimated_minutes NUMERIC(10,2),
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
-- WORKOUT_EXERCISES (esercizi materializzati per workout)
-- NOTE:
--  - rimuoviamo ogni riferimento a template
--  - aggiungiamo training_plan_id denormalizzato per query veloci (mantenuto tramite trigger)
-- ============================
CREATE TABLE workout_exercises (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  workout_id UUID NOT NULL REFERENCES workouts(id) ON DELETE CASCADE,
  training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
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

-- trigger updated_at
CREATE TRIGGER trg_workout_exercises_updated
  BEFORE UPDATE ON workout_exercises
  FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

-- trigger per popolare/validare training_plan_id basato sul workout
CREATE OR REPLACE FUNCTION set_workout_exercise_training_plan() RETURNS TRIGGER AS $$
DECLARE
  tp_uuid UUID;
BEGIN
  SELECT training_plan_id INTO tp_uuid FROM workouts WHERE id = NEW.workout_id;
  IF tp_uuid IS NULL THEN
    RAISE EXCEPTION 'Workout % not found or has no training_plan_id', NEW.workout_id;
  END IF;
  -- sovrascrive/assicura coerenza
  NEW.training_plan_id := tp_uuid;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_set_workout_exercise_training_plan
  BEFORE INSERT OR UPDATE ON workout_exercises
  FOR EACH ROW EXECUTE FUNCTION set_workout_exercise_training_plan();

CREATE INDEX idx_workout_exercises_workout ON workout_exercises (workout_id);
CREATE INDEX idx_workout_exercises_exercise ON workout_exercises (exercise_id);
CREATE INDEX idx_workout_exercises_plan ON workout_exercises (training_plan_id);

-- ============================
-- CONFIGURED_EXERCISES (esercizi configurati materializzati / legati al workout)
-- NOTE:
--  - rimosso riferimento a workout_template_exercise_id (non usiamo template)
--  - collegamento primario a workout_exercise_id (NOT NULL)
--  - aggiunto training_plan_id denormalizzato (popolato tramite trigger) per query dirette
-- ============================
CREATE TABLE configured_exercises (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID,
    base_exercise_id UUID REFERENCES exercises(id),
    -- workout_template_exercise_id rimosso perché non usiamo template
    workout_exercise_id UUID NOT NULL REFERENCES workout_exercises(id) ON DELETE CASCADE,
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    notes TEXT,
    name VARCHAR(255),
    progression_data JSONB,
    reps varchar(255),
    rpe numeric(4,2),
    sets integer,
    tempo varchar(255),
    average_rep_time varchar(255),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TRIGGER trg_configured_exercises_updated
  BEFORE UPDATE ON configured_exercises
  FOR EACH ROW EXECUTE FUNCTION set_updated_at_column();

-- trigger per popolare/validare training_plan_id basato sul workout_exercise -> workout -> training_plan
CREATE OR REPLACE FUNCTION set_configured_exercise_training_plan() RETURNS TRIGGER AS $$
DECLARE
  tp_uuid UUID;
BEGIN
  IF NEW.workout_exercise_id IS NULL THEN
    RAISE EXCEPTION 'configured_exercises.workout_exercise_id cannot be null';
  END IF;

  SELECT we.training_plan_id INTO tp_uuid
    FROM workout_exercises we
    WHERE we.id = NEW.workout_exercise_id;

  IF tp_uuid IS NULL THEN
    RAISE EXCEPTION 'workout_exercise % not found or missing training_plan_id', NEW.workout_exercise_id;
  END IF;

  NEW.training_plan_id := tp_uuid;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_set_configured_exercise_training_plan
  BEFORE INSERT OR UPDATE ON configured_exercises
  FOR EACH ROW EXECUTE FUNCTION set_configured_exercise_training_plan();

CREATE INDEX idx_configured_exercises_user ON configured_exercises (user_id);
CREATE INDEX idx_configured_exercises_base_exercise ON configured_exercises (base_exercise_id);
CREATE INDEX idx_configured_exercises_workout_exercise ON configured_exercises (workout_exercise_id);
CREATE INDEX idx_configured_exercises_plan ON configured_exercises (training_plan_id);

-- ============================
-- PICCOLI INDICI UTILI PER PREVIEW/QUERY
-- ============================
CREATE INDEX idx_training_plans_active_start ON training_plans (start_date) WHERE status IN ('draft','active','published');

-- Fine file
