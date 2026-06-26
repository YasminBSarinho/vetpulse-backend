CREATE TABLE veterinario (
     id UUID PRIMARY KEY,
     usuario_id UUID NOT NULL,
     clinica_id UUID NOT NULL,
     crmv VARCHAR(30) NOT NULL,
     especialidade VARCHAR(100),
     ativo BOOLEAN NOT NULL DEFAULT TRUE,
     created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
     updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

     CONSTRAINT fk_veterinario_usuario
         FOREIGN KEY (usuario_id)
             REFERENCES usuario (id)
             ON DELETE RESTRICT,

     CONSTRAINT fk_veterinario_clinica
         FOREIGN KEY (clinica_id)
             REFERENCES clinica (id)
             ON DELETE RESTRICT,

     CONSTRAINT uk_veterinario_usuario
         UNIQUE (usuario_id),

     CONSTRAINT uk_veterinario_crmv
         UNIQUE (crmv)
    );