-- Inserta 4 órdenes de atención para pacientes reales de la tabla
INSERT INTO orden_atencion (
    id_orden_atencion,
    id_paciente,
    numero_ticket,
    fecha_hora,
    estado,
    origen
)
SELECT
    v.id_orden,
    p.id_paciente,
    v.ticket,
    CURRENT_TIMESTAMP,
    v.estado,
    v.origen
FROM paciente p
JOIN (
    VALUES
        ('12345678', 1, 1, 'En espera', 'Sin cita'),
        ('70112233', 2, 2, 'En espera', 'Con cita'),
        ('70223344', 3, 3, 'Triado',    'Con cita'),
        ('70334455', 4, 4, 'En espera', 'Sin cita')
) AS v(dni, id_orden, ticket, estado, origen)
  ON p.dni = v.dni;