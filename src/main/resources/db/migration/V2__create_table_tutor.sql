CREATE TABLE tutor (
   id UUID PRIMARY KEY,
   usuario_id UUID NOT NULL,
   created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
   updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

   CONSTRAINT fk_tutor_usuario
       FOREIGN KEY (usuario_id)
           REFERENCES usuario (id)
           ON DELETE RESTRICT,

   CONSTRAINT uk_tutor_usuario
       UNIQUE (usuario_id)
);
