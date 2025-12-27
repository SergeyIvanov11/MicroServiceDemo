CREATE TYPE workstation_type AS ENUM (
    'MACOS',
    'WINDOWS',
    'LINUX'
);

CREATE TABLE if not exists public.workstations
(
    id        SERIAL PRIMARY KEY,
    address   VARCHAR(100)   NOT NULL,
    type      workstation_type NOT NULL
);