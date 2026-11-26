-- =====================================================================
-- SIGAM - Datos iniciales (catálogos y usuarios de PRUEBA)
-- Ejecutar DESPUÉS de 01_schema.sql, conectado a la base "sigam".
--
-- Usuarios de prueba (todos con la misma clave: Sigam2026!)
--   admin        -> Administrador
--   admision1    -> Personal de admisión
--   enfermero1   -> Enfermero
--   medico1      -> Médico
-- Cambiar estas claves antes de cualquier uso real.
-- La clave está guardada en el formato sal$hash que genera HashUtil.
-- =====================================================================

-- ---------------------------------------------------------------------
-- Roles (los códigos MED / ENF / ADM / ADMIN y los nombres exactos son
-- los que usan PersonalService y los servlets en verificarRol)
-- ---------------------------------------------------------------------
INSERT INTO rol (codigo_rol, nombre, descripcion) VALUES
    ('ADMIN', 'Administrador',         'Gestiona usuarios, personal, cupos y reportes'),
    ('MED',   'Médico',                'Atiende pacientes y emite referencias'),
    ('ENF',   'Enfermero',             'Registra el triaje de los pacientes'),
    ('ADM',   'Personal de admisión',  'Registra pacientes, citas y asistencia');

-- ---------------------------------------------------------------------
-- Usuarios de prueba (DNI ficticios)
-- ---------------------------------------------------------------------
INSERT INTO usuario (codigo_usuario, dni, nombres, apellidos, clave, estado, id_rol) VALUES
    ('admin',      '70000001', 'Administrador', 'del Sistema',
     'eFlLCTIsYj1PfuNyMblIng==$DfHhFJ+Qdvs+Dfcep6StxNb6pPaeGDMS2ZW03+SlB2U=', 'Activo',
     (SELECT id_rol FROM rol WHERE codigo_rol = 'ADMIN')),
    ('admision1',  '70000002', 'Personal',      'de Admisión',
     'eFlLCTIsYj1PfuNyMblIng==$DfHhFJ+Qdvs+Dfcep6StxNb6pPaeGDMS2ZW03+SlB2U=', 'Activo',
     (SELECT id_rol FROM rol WHERE codigo_rol = 'ADM')),
    ('enfermero1', '70000003', 'Enfermero',     'de Prueba',
     'eFlLCTIsYj1PfuNyMblIng==$DfHhFJ+Qdvs+Dfcep6StxNb6pPaeGDMS2ZW03+SlB2U=', 'Activo',
     (SELECT id_rol FROM rol WHERE codigo_rol = 'ENF')),
    ('medico1',    '70000004', 'Médico',        'de Prueba',
     'eFlLCTIsYj1PfuNyMblIng==$DfHhFJ+Qdvs+Dfcep6StxNb6pPaeGDMS2ZW03+SlB2U=', 'Activo',
     (SELECT id_rol FROM rol WHERE codigo_rol = 'MED'));

-- Perfiles (especialización de cada usuario)
INSERT INTO administrador (id_usuario, cargo)
    VALUES ((SELECT id_usuario FROM usuario WHERE codigo_usuario = 'admin'), 'Administrador del sistema');

INSERT INTO personal_admision (id_usuario, turno)
    VALUES ((SELECT id_usuario FROM usuario WHERE codigo_usuario = 'admision1'), 'Mañana');

INSERT INTO enfermero (id_usuario, numero_cep)
    VALUES ((SELECT id_usuario FROM usuario WHERE codigo_usuario = 'enfermero1'), 'CEP10001');

INSERT INTO medico (id_usuario, numero_cmp)
    VALUES ((SELECT id_usuario FROM usuario WHERE codigo_usuario = 'medico1'), 'CMP10001');

-- ---------------------------------------------------------------------
-- Consultorios de Medicina General
-- ---------------------------------------------------------------------
INSERT INTO consultorio (codigo, nombre) VALUES
    ('MG01', 'Medicina General 1'),
    ('MG02', 'Medicina General 2');

-- ---------------------------------------------------------------------
-- Establecimientos de destino de las referencias (según el informe)
-- ---------------------------------------------------------------------
INSERT INTO establecimiento_salud (codigo, nombre, direccion, tipo_establecimiento) VALUES
    ('HHU',   'Hospital Hipólito Unanue', 'El Agustino, Lima', 'Hospital'),
    ('CSMLM', 'CS Mental La Molina',      'La Molina, Lima',   'Salud mental');

-- ---------------------------------------------------------------------
-- Catálogo básico de diagnósticos CIE-10 (ampliable)
-- ---------------------------------------------------------------------
INSERT INTO diagnostico_cie10 (codigo, descripcion) VALUES
    ('J00',   'Rinofaringitis aguda (resfriado común)'),
    ('J02.9', 'Faringitis aguda, no especificada'),
    ('J06.9', 'Infección aguda de las vías respiratorias superiores, no especificada'),
    ('A09',   'Diarrea y gastroenteritis de presunto origen infeccioso'),
    ('K29.7', 'Gastritis, no especificada'),
    ('N39.0', 'Infección de vías urinarias, sitio no especificado'),
    ('I10',   'Hipertensión esencial (primaria)'),
    ('E11.9', 'Diabetes mellitus tipo 2, sin mención de complicación'),
    ('M54.5', 'Lumbago no especificado'),
    ('R51',   'Cefalea'),
    ('L30.9', 'Dermatitis, no especificada'),
    ('Z00.0', 'Examen médico general');