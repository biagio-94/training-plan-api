-- ============================
-- ENUM TYPES
-- ============================
CREATE TYPE training_plan_status AS ENUM ('draft', 'active', 'published', 'archived');
CREATE TYPE macro_cycle_focus AS ENUM ('forza', 'ipertrofia', 'resistenza', 'mobilità', 'recupero', 'personalizzato');
CREATE TYPE exercise_difficulty AS ENUM ('beginner', 'intermediate', 'advanced');

-- ============================
-- TRAINING PLANS
-- ============================
CREATE TABLE training_plans (
    id UUID PRIMARY KEY,
    customer_id UUID NOT NULL,
    trainer_id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    notes TEXT,
    total_microcycles INTEGER NOT NULL CHECK (total_microcycles > 0),
    microcycle_duration_days INTEGER NOT NULL CHECK (microcycle_duration_days > 0),
    days_per_microcycle INTEGER NOT NULL CHECK (days_per_microcycle > 0),
    start_date DATE NOT NULL,
    end_date DATE,
    status training_plan_status DEFAULT 'draft',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- ============================
-- MACRO CYCLES (PHASES / MESOCICLI)
-- ============================
CREATE TABLE macro_cycles (
    id UUID PRIMARY KEY,
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    focus macro_cycle_focus NOT NULL,
    start_microcycle INTEGER NOT NULL CHECK (start_microcycle >= 1),
    end_microcycle INTEGER NOT NULL CHECK (end_microcycle >= start_microcycle),
    notes TEXT,
    -- ulteriore validazione cross-table via trigger/app consigliata
    CONSTRAINT macro_cycle_positive_start CHECK (start_microcycle >= 1)
);

-- ============================
-- MICROCYCLES (UNITA' DI PIANIFICAZIONE - ESPLICITE) con FK a macro_cycles (Opzione B)
-- ============================
CREATE TABLE microcycles (
    id UUID PRIMARY KEY,
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    microcycle_index INTEGER NOT NULL, -- 1..total_microcycles
    macro_cycle_id UUID REFERENCES macro_cycles(id) ON DELETE SET NULL, -- Opzione B: FK esplicita
    start_date DATE, -- opzionale: data di inizio del microciclo
    end_date DATE,   -- opzionale: data di fine del microciclo
    notes TEXT,
    UNIQUE (training_plan_id, microcycle_index),
    CHECK (microcycle_index >= 1)
);

-- Nota: per garantire che microcycle_index <= training_plans.total_microcycles serve un controllo applicativo o trigger.

-- ============================
-- WORKOUT TEMPLATES (DEFINIZIONI RIUTILIZZABILI)
-- ============================
CREATE TABLE workout_templates (
    id UUID PRIMARY KEY,
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    macro_cycle_id UUID REFERENCES macro_cycles(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    day_index INTEGER NOT NULL, -- giorno relativo dentro il microciclo (1..days_per_microcycle)
    notes TEXT,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- ============================
-- WORKOUT INSTANCES (ASSOCIAZIONE TEMPLATE <-> MICROCICLO)
-- ============================
CREATE TABLE workout_instances (
    id UUID PRIMARY KEY,
    template_id UUID NOT NULL REFERENCES workout_templates(id) ON DELETE CASCADE,
    microcycle_id UUID NOT NULL REFERENCES microcycles(id) ON DELETE CASCADE,
    scheduled_date DATE, -- opzionale: data specifica se vuoi calendario
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    UNIQUE (template_id, microcycle_id)
);

-- ============================
-- EXERCISE LIBRARY (PUBBLICA)
-- ============================
CREATE TABLE exercises (
    id VARCHAR(255) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    primary_muscles VARCHAR(255)[],
    secondary_muscles VARCHAR(255)[],
    muscle_distribution JSONB,
    equipment VARCHAR(255)[],
    difficulty exercise_difficulty,
    tags VARCHAR(255)[],
    average_rep_time NUMERIC(10, 2),
    estimated_minutes NUMERIC(10, 2),
    progression_data JSONB
);

-- ============================
-- CONFIGURED EXERCISES (USER PRESETS)
-- ============================
CREATE TABLE configured_exercises (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    base_exercise_id VARCHAR(255) NOT NULL REFERENCES exercises(id),
    name VARCHAR(255) NOT NULL,
    sets INTEGER,
    reps VARCHAR(50),
    tempo VARCHAR(50),
    rpe NUMERIC(4, 2),
    notes TEXT,
    progression_data JSONB
);

-- ============================
-- WORKOUT TEMPLATE EXERCISES (Esercizi definiti sul template)
-- ============================
CREATE TABLE workout_template_exercises (
    id UUID PRIMARY KEY,
    workout_template_id UUID NOT NULL REFERENCES workout_templates(id) ON DELETE CASCADE,
    exercise_id VARCHAR(255) NOT NULL REFERENCES exercises(id),
    configured_exercise_id UUID REFERENCES configured_exercises(id) ON DELETE SET NULL,
    position INTEGER NOT NULL,
    sets INTEGER,
    reps VARCHAR(50),
    tempo VARCHAR(50),
    progressions JSONB, -- regole di alto livello (es. "aumenta 1 rep ogni 2 microcicli")
    notes TEXT,
    estimated_minutes NUMERIC(10,2) -- opzionale: stima per esercizio
);

-- ============================
-- WORKOUT INSTANCE EXERCISES (Esercizi materializzati per l'istanza del microciclo)
-- ============================
CREATE TABLE workout_instance_exercises (
    id UUID PRIMARY KEY,
    workout_instance_id UUID NOT NULL REFERENCES workout_instances(id) ON DELETE CASCADE,
    workout_template_exercise_id UUID REFERENCES workout_template_exercises(id) ON DELETE SET NULL,
    exercise_id VARCHAR(255) NOT NULL REFERENCES exercises(id),
    position INTEGER NOT NULL,
    sets INTEGER,
    reps VARCHAR(50),
    tempo VARCHAR(50),
    estimated_minutes NUMERIC(10,2),
    notes TEXT
);

-- ============================
-- PROGRESSION TYPES (TIPOLOGIE DISPONIBILI)
-- ============================
CREATE TABLE progression_types (
    id VARCHAR(255) PRIMARY KEY,
    code VARCHAR(100) NOT NULL UNIQUE,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    default_params JSONB
);

-- ============================
-- PROGRESSION RULES (NORMALIZZATE) - suggerito
-- ============================
CREATE TABLE progression_rules (
    id UUID PRIMARY KEY,
    owner_user_id UUID, -- opzionale: regole user-specifiche
    target_table VARCHAR(50) NOT NULL, -- 'workout_template_exercise' | 'configured_exercise' | ...
    target_id UUID NOT NULL,           -- id della riga target (semantico)
    progression_type_id VARCHAR(255) REFERENCES progression_types(id),
    params JSONB,  -- parametri della rule (es. { "delta": 1, "unit": "rep", "freq_microcycles": 2 })
    start_microcycle INTEGER NOT NULL DEFAULT 1,
    duration_microcycles INTEGER, -- opzionale: per quanto dura la regola
    max_applications INTEGER,
    conditions JSONB,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- ============================
-- USER SETTINGS
-- ============================
CREATE TABLE user_settings (
    user_id UUID PRIMARY KEY,
    session_limit_minutes INTEGER
);

-- ============================
-- INDICI UTILI
-- ============================
CREATE INDEX idx_macro_cycles_plan ON macro_cycles (training_plan_id);
CREATE INDEX idx_microcycles_plan ON microcycles (training_plan_id, microcycle_index);
CREATE INDEX idx_microcycles_macro ON microcycles (macro_cycle_id);
CREATE INDEX idx_workout_templates_plan ON workout_templates (training_plan_id);
CREATE INDEX idx_workout_templates_macro ON workout_templates (macro_cycle_id);
CREATE INDEX idx_workout_instances_microcycle ON workout_instances (microcycle_id);
CREATE INDEX idx_workout_instances_template ON workout_instances (template_id);
CREATE INDEX idx_configured_exercises_user ON configured_exercises (user_id);
CREATE INDEX idx_configured_exercises_base ON configured_exercises (base_exercise_id);
CREATE INDEX idx_wt_exercises_template ON workout_template_exercises (workout_template_id);
CREATE INDEX idx_wi_exercises_instance ON workout_instance_exercises (workout_instance_id);
CREATE INDEX idx_progression_rules_owner ON progression_rules (owner_user_id);
CREATE INDEX idx_exercises_tags ON exercises USING gin (tags);