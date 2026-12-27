ALTER TABLE citas DROP CONSTRAINT chk_citas_estado;

ALTER TABLE citas ADD CONSTRAINT chk_citas_estado
  CHECK (estado::text = ANY (ARRAY[
    'PENDIENTE_CONFIRMACION',
    'CONFIRMADA',
    'RECHAZADA',
    'PROPUESTA_TALLER',
    'CANCELADA',
    'FINALIZADA'
  ]::text[]));