INSERT INTO consultorio (codigo, nombre)
VALUES
    ('MG-1',  'Medicina General 1'),
    ('MG-2',  'Medicina General 2'),
    ('ENF-1', 'Enfermería / Triaje')
ON CONFLICT (codigo) DO NOTHING;

INSERT INTO programacion_cupos (id_consultorio, id_medico, fecha, turno, cupos_programados)
VALUES
    (
        (SELECT id_consultorio FROM consultorio WHERE codigo = 'MG-1' LIMIT 1),
        (SELECT id_usuario FROM medico WHERE numero_cmp = 'CMP10001' LIMIT 1),
        DATE '2026-11-27',
        'Mañana',
        15
    ),
    (
        (SELECT id_consultorio FROM consultorio WHERE codigo = 'MG-1' LIMIT 1),
        (SELECT id_usuario FROM medico WHERE numero_cmp = 'CMP10001' LIMIT 1),
        DATE '2026-11-28',
        'Mañana',
        12
    ),
    (
        (SELECT id_consultorio FROM consultorio WHERE codigo = 'MG-2' LIMIT 1),
        (SELECT id_usuario FROM medico WHERE numero_cmp = 'CMP10002' LIMIT 1),
        DATE '2026-11-27',
        'Tarde',
        15
    )
ON CONFLICT (id_consultorio, fecha, turno) DO NOTHING;