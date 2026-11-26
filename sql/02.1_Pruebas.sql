-- =====================================================================
-- 1. PACIENTES E HISTORIAS CLÍNICAS
-- =====================================================================
INSERT INTO paciente (
    dni, nombres, apellidos, fecha_nacimiento, sexo,
    telefono, correo, direccion, condicion_sis, estado_validacion
)
VALUES
    ('70112233', 'María Elena',  'Gutiérrez Ramos', DATE '1995-04-12', 'F', '987654321', 'maria.gutierrez@correo.pe', 'Av. La Molina 1240, La Molina', 'Vigente',    'Validado'),
    ('70223344', 'Jorge Luis',   'Quispe Condori',   DATE '1988-09-23', 'M', '987112233', 'jorge.quispe@correo.pe',    'Jr. Los Ingenieros 450, La Molina', 'No vigente', 'Validado'),
    ('70334455', 'Ana Sofía',    'Chávez Torres',   DATE '2001-01-15', 'F', '999887766', NULL,                        'Calle Las Flores 210, La Molina',  'Pendiente',  'No validado')
ON CONFLICT (dni) DO NOTHING;

-- Crear historia clínica para cada paciente si aún no tiene una
INSERT INTO historia_clinica (id_paciente, fecha_apertura, antecedentes)
SELECT
    p.id_paciente,
    CURRENT_DATE,
    CASE p.dni
        WHEN '70112233' THEN 'Sin alergias medicamentosas conocidas.'
        WHEN '70223344' THEN 'Control periódico de presión arterial.'
        ELSE 'Antecedentes pendientes de evaluación.'
    END
FROM paciente p
WHERE p.dni IN ('70112233', '70223344', '70334455')
  AND NOT EXISTS (
      SELECT 1 FROM historia_clinica hc WHERE hc.id_paciente = p.id_paciente
  );

-- =====================================================================
-- 2. DIAGNÓSTICOS CIE-10
-- =====================================================================
INSERT INTO diagnostico_cie10 (codigo, descripcion)
VALUES
    ('J00', 'Rinofaringitis aguda (resfriado común)'),
    ('I10', 'Hipertensión esencial (primaria)'),
    ('K29.7', 'Gastritis, no especificada'),
    ('E11.9', 'Diabetes mellitus tipo 2, sin mención de complicación')
ON CONFLICT (codigo) DO NOTHING;

-- =====================================================================
-- 3. CITA MÉDICA Y ORDEN DE ATENCIÓN (usando la programación del 2026-11-27)
-- =====================================================================
INSERT INTO cita_medica (id_paciente, id_programacion, estado, costo)
SELECT
    p.id_paciente,
    pc.id_programacion,
    'Programada',
    5.00
FROM paciente p
CROSS JOIN programacion_cupos pc
WHERE p.dni = '70112233'
  AND pc.fecha = DATE '2026-11-27'
  AND pc.turno = 'Mañana'
  AND NOT EXISTS (
      SELECT 1 FROM cita_medica cm
      WHERE cm.id_paciente = p.id_paciente AND cm.id_programacion = pc.id_programacion
  )
LIMIT 1;

-- Orden de atención vinculada a la cita anterior
INSERT INTO orden_atencion (id_paciente, id_cita, estado, numero_ticket, origen)
SELECT
    cm.id_paciente,
    cm.id_cita,
    'Triado',
    1,
    'Con cita'
FROM cita_medica cm
JOIN paciente p ON cm.id_paciente = p.id_paciente
WHERE p.dni = '70112233'
  AND NOT EXISTS (
      SELECT 1 FROM orden_atencion oa WHERE oa.id_cita = cm.id_cita
  )
LIMIT 1;

-- =====================================================================
-- 4. REGISTRO DE ATENCIÓN MÉDICA (ejemplo sobre la orden anterior)
-- =====================================================================
INSERT INTO registro_atencion_medica (
    id_orden_atencion, id_historia_clinica, id_medico, id_diagnostico,
    fecha, motivo_consulta, tratamiento, indicaciones
)
SELECT
    oa.id_orden_atencion,
    hc.id_historia_clinica,
    4, -- id_usuario del médico (ajusta si usas otro médico existente en tabla medico)
    d.id_diagnostico,
    DATE '2026-11-27',
    'Congestión nasal y malestar general de 2 días de evolución.',
    'Hidratación oral abundante y paracetamol 500 mg cada 8 horas si hay fiebre o dolor.',
    'Control en 72 horas o acudir antes si presenta dificultad respiratoria.'
FROM orden_atencion oa
JOIN historia_clinica hc ON oa.id_paciente = hc.id_paciente
JOIN diagnostico_cie10 d ON d.codigo = 'J00'
JOIN paciente p ON oa.id_paciente = p.id_paciente
JOIN medico m ON m.id_usuario = 4
WHERE p.dni = '70112233'
  AND NOT EXISTS (
      SELECT 1 FROM registro_atencion_medica ram
      WHERE ram.id_orden_atencion = oa.id_orden_atencion
  )
LIMIT 1;