CREATE TABLE IF NOT EXISTS rol (
    id_rol SERIAL PRIMARY KEY,
    codigo_rol VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS usuario (
    id_usuario SERIAL PRIMARY KEY,
    codigo_usuario VARCHAR(30) NOT NULL UNIQUE,
    dni VARCHAR(15) NOT NULL UNIQUE,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    clave VARCHAR(255) NOT NULL,
    estado VARCHAR(20) NOT NULL DEFAULT 'Activo',
    id_rol INTEGER NOT NULL REFERENCES rol(id_rol)
);

CREATE TABLE IF NOT EXISTS administrador (
    id_usuario INTEGER PRIMARY KEY REFERENCES usuario(id_usuario) ON DELETE CASCADE,
    cargo VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS medico (
    id_usuario INTEGER PRIMARY KEY REFERENCES usuario(id_usuario) ON DELETE CASCADE,
    numero_cmp VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS enfermero (
    id_usuario INTEGER PRIMARY KEY REFERENCES usuario(id_usuario) ON DELETE CASCADE,
    numero_cep VARCHAR(20) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS personal_admision (
    id_usuario INTEGER PRIMARY KEY REFERENCES usuario(id_usuario) ON DELETE CASCADE,
    turno VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS consultorio (
    id_consultorio SERIAL PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS programacion_cupos (
    id_programacion SERIAL PRIMARY KEY,
    id_consultorio INTEGER NOT NULL REFERENCES consultorio(id_consultorio),
    id_medico INTEGER NOT NULL REFERENCES medico(id_usuario),
    fecha DATE NOT NULL CHECK (EXTRACT(ISODOW FROM fecha) BETWEEN 1 AND 6),
    turno VARCHAR(20) NOT NULL CHECK (turno IN ('Mañana', 'Tarde')),
    cupos_programados INTEGER NOT NULL CHECK (cupos_programados > 0),
    UNIQUE (id_consultorio, fecha, turno)
);

CREATE TABLE IF NOT EXISTS paciente (
    id_paciente SERIAL PRIMARY KEY,
    dni VARCHAR(15) NOT NULL UNIQUE,
    nombres VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    sexo VARCHAR(5) NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    correo VARCHAR(120),
    direccion VARCHAR(200) NOT NULL,
    condicion_sis VARCHAR(30) NOT NULL,
    estado_validacion VARCHAR(30) NOT NULL
);

CREATE TABLE IF NOT EXISTS historia_clinica (
    id_historia_clinica SERIAL PRIMARY KEY,
    id_paciente INTEGER NOT NULL UNIQUE REFERENCES paciente(id_paciente),
    fecha_apertura DATE NOT NULL DEFAULT CURRENT_DATE,
    antecedentes TEXT
);

CREATE TABLE IF NOT EXISTS cita_medica (
    id_cita SERIAL PRIMARY KEY,
    id_paciente INTEGER NOT NULL REFERENCES paciente(id_paciente),
    id_programacion INTEGER NOT NULL REFERENCES programacion_cupos(id_programacion),
    fecha_registro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    estado VARCHAR(30) NOT NULL,
    costo NUMERIC(10, 2) NOT NULL DEFAULT 0.00
);

CREATE TABLE IF NOT EXISTS orden_atencion (
    id_orden_atencion SERIAL PRIMARY KEY,
    id_paciente INTEGER NOT NULL REFERENCES paciente(id_paciente),
    id_cita INTEGER UNIQUE REFERENCES cita_medica(id_cita),
    fecha_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    estado VARCHAR(30) NOT NULL,
    numero_ticket INTEGER NOT NULL,
    origen VARCHAR(20) NOT NULL CHECK (origen IN ('Con cita', 'Sin cita'))
);

CREATE TABLE IF NOT EXISTS diagnostico_cie10 (
    id_diagnostico SERIAL PRIMARY KEY,
    codigo VARCHAR(20) NOT NULL UNIQUE,
    descripcion VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS registro_atencion_medica (
    id_atencion SERIAL PRIMARY KEY,
    id_orden_atencion INTEGER NOT NULL UNIQUE REFERENCES orden_atencion(id_orden_atencion),
    id_historia_clinica INTEGER NOT NULL REFERENCES historia_clinica(id_historia_clinica),
    id_medico INTEGER NOT NULL REFERENCES medico(id_usuario),
    id_diagnostico INTEGER NOT NULL REFERENCES diagnostico_cie10(id_diagnostico),
    fecha DATE NOT NULL DEFAULT CURRENT_DATE,
    motivo_consulta TEXT NOT NULL,
    tratamiento TEXT NOT NULL,
    indicaciones TEXT
);