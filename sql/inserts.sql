INSERT INTO rol (codigo_rol, nombre)
VALUES
    ('ADMIN', 'Administrador'),
    ('MED',   'Médico'),
    ('ENF',   'Enfermero'),
    ('ADM',   'Personal de admisión')
ON CONFLICT (codigo_rol) DO NOTHING;

INSERT INTO usuario (codigo_usuario, dni, nombres, apellidos, clave, estado, id_rol)
VALUES
    ('USR-ADM01', '40111222', 'Andrea',  'Soto Vargas',     'sal$hash_de_prueba', 'Activo', (SELECT id_rol FROM rol WHERE codigo_rol = 'ADMIN' LIMIT 1)),
    ('USR-MED01', '40222333', 'Marco',   'Delgado Salas',   'sal$hash_de_prueba', 'Activo', (SELECT id_rol FROM rol WHERE codigo_rol = 'MED'   LIMIT 1)),
    ('USR-MED02', '42345678', 'Lucía',   'Paredes Flores',  'sal$hash_de_prueba', 'Activo', (SELECT id_rol FROM rol WHERE codigo_rol = 'MED'   LIMIT 1)),
    ('USR-ENF01', '43456789', 'Valeria', 'Rojas Huamán',    'sal$hash_de_prueba', 'Activo', (SELECT id_rol FROM rol WHERE codigo_rol = 'ENF'   LIMIT 1)),
    ('USR-ADMISION01', '44567890', 'Diego', 'Salazar Vega', 'sal$hash_de_prueba', 'Activo', (SELECT id_rol FROM rol WHERE codigo_rol = 'ADM'   LIMIT 1))
ON CONFLICT (codigo_usuario) DO NOTHING;

INSERT INTO administrador (id_usuario, cargo)
SELECT id_usuario, 'Jefe de Operaciones'
FROM usuario WHERE codigo_usuario = 'USR-ADM01'
ON CONFLICT (id_usuario) DO NOTHING;

INSERT INTO medico (id_usuario, numero_cmp)
SELECT id_usuario, 'CMP10001'
FROM usuario WHERE codigo_usuario = 'USR-MED01'
ON CONFLICT (id_usuario) DO NOTHING;

INSERT INTO medico (id_usuario, numero_cmp)
SELECT id_usuario, 'CMP10002'
FROM usuario WHERE codigo_usuario = 'USR-MED02'
ON CONFLICT (id_usuario) DO NOTHING;

INSERT INTO enfermero (id_usuario, numero_cep)
SELECT id_usuario, 'CEP20001'
FROM usuario WHERE codigo_usuario = 'USR-ENF01'
ON CONFLICT (id_usuario) DO NOTHING;

INSERT INTO personal_admision (id_usuario, turno)
SELECT id_usuario, 'Mañana'
FROM usuario WHERE codigo_usuario = 'USR-ADMISION01'
ON CONFLICT (id_usuario) DO NOTHING;