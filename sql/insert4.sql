INSERT INTO registro_atencion_medica (
    id_atencion,
    id_orden_atencion,
    id_historia_clinica,
    id_medico,
    id_diagnostico,
    fecha,
    motivo_consulta,
    tratamiento,
    indicaciones
)
VALUES
    (6, 2, 2, 4, 2, CURRENT_DATE, 'Faringitis leve', 'Ibuprofeno 400 mg cada 8 horas por 3 días', 'Gárgaras con agua tibia y sal'),
    (7, 3, 3, 5, 3, CURRENT_DATE, 'Dolor abdominal leve', 'Omeprazol 20 mg en ayunas por 7 días', 'Dieta blanda y evitar irritantes'),
    (8, 4, 4, 5, 4, CURRENT_DATE, 'Control médico general', 'Sin medicación actual', 'Mantener hábitos saludables y control en 6 meses');