INSERT INTO triaje (
    id_orden_atencion,
    id_enfermero,
    fecha_hora,
    temperatura,
    presion_arterial,
    frecuencia_cardiaca,
    peso,
    talla,
    sintomas,
    prioridad
)
VALUES
    (3, 3, CURRENT_TIMESTAMP, 37.9, '125/80', 88, 74.2, 1.72, 'Dolor de cabeza y malestar general', 'II'),
    (2, 3, CURRENT_TIMESTAMP, 36.6, '112/72', 70, 58.0, 1.60, 'Control de rutina', 'III');