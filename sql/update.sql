CREATE TABLE IF NOT EXISTS triage (
    id_triage SERIAL PRIMARY KEY,
    id_orden_atencion INTEGER REFERENCES orden_atencion(id_orden_atencion),
    id_paciente INTEGER REFERENCES paciente(id_paciente),
    id_enfermero INTEGER REFERENCES enfermero(id_usuario),
    peso_kg NUMERIC(5,2),
    talla_m NUMERIC(4,2),
    temperatura NUMERIC(4,1),
    presion_arterial VARCHAR(20),
    frecuencia_cardiaca INTEGER,
    frecuencia_respiratoria INTEGER,
    saturacion_o2 INTEGER,
    observaciones TEXT,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);