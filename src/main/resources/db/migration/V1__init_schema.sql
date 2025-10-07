-- Create custom ENUM types for status and focus to enforce constraints
CREATE TYPE training_plan_status AS ENUM ('draft', 'active', 'published', 'archived');
CREATE TYPE macro_cycle_focus AS ENUM ('forza', 'ipertrofia', 'resistenza', 'mobilità', 'recupero', 'personalizzato');
CREATE TYPE exercise_difficulty AS ENUM ('beginner', 'intermediate', 'advanced');

-- Table for Training Plans
CREATE TABLE training_plans (
    id UUID PRIMARY KEY,
    customer_id UUID NOT NULL,
    trainer_id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    notes TEXT,
    total_microcycles INTEGER NOT NULL,
    microcycle_duration_days INTEGER NOT NULL,
    days_per_microcycle INTEGER NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    status training_plan_status DEFAULT 'draft',
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

-- Table for MacroCycles (Phases)
CREATE TABLE macro_cycles (
    id UUID PRIMARY KEY,
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    focus macro_cycle_focus NOT NULL,
    start_microcycle INTEGER NOT NULL,
    end_microcycle INTEGER NOT NULL,
    notes TEXT
);

-- Table for Workouts (Training Days)
CREATE TABLE workouts (
    id UUID PRIMARY KEY,
    training_plan_id UUID NOT NULL REFERENCES training_plans(id) ON DELETE CASCADE,
    macro_cycle_id UUID REFERENCES macro_cycles(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    day_index INTEGER NOT NULL,
    notes TEXT
);

-- Table for the public Exercise Library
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

-- Table for user-configured exercises (presets in their library)
CREATE TABLE configured_exercises (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL, -- To associate with the user
    base_exercise_id VARCHAR(255) NOT NULL REFERENCES exercises(id),
    name VARCHAR(255) NOT NULL,
    sets INTEGER,
    reps VARCHAR(50),
    tempo VARCHAR(50),
    rpe NUMERIC(4, 2),
    notes TEXT,
    progression_data JSONB
);

-- Table linking exercises to a specific workout instance (WorkoutExercise)
CREATE TABLE workout_exercises (
    id UUID PRIMARY KEY,
    workout_id UUID NOT NULL REFERENCES workouts(id) ON DELETE CASCADE,
    exercise_id VARCHAR(255) NOT NULL REFERENCES exercises(id),
    configured_exercise_id UUID REFERENCES configured_exercises(id) ON DELETE SET NULL,
    position INTEGER NOT NULL,
    sets INTEGER,
    reps VARCHAR(50),
    tempo VARCHAR(50),
    progressions JSONB,
    notes TEXT
);

-- Table for available progression types
CREATE TABLE progression_types (
    id VARCHAR(255) PRIMARY KEY,
    code VARCHAR(100) NOT NULL UNIQUE,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    default_params JSONB
);

-- Table for user-specific settings
CREATE TABLE user_settings (
    user_id UUID PRIMARY KEY,
    session_limit_minutes INTEGER
);

-- Indexes for foreign keys and frequently queried columns
CREATE INDEX ON macro_cycles (training_plan_id);
CREATE INDEX ON workouts (training_plan_id);
CREATE INDEX ON workouts (macro_cycle_id);
CREATE INDEX ON configured_exercises (user_id);
CREATE INDEX ON configured_exercises (base_exercise_id);
CREATE INDEX ON workout_exercises (workout_id);
CREATE INDEX ON workout_exercises (exercise_id);
CREATE INDEX ON workout_exercises (configured_exercise_id);