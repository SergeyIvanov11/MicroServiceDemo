CREATE TABLE if not exists public.employees
(
    id             SERIAL PRIMARY KEY,
    name           VARCHAR(50) NOT NULL,
    workstation_id INT NOT NULL
);