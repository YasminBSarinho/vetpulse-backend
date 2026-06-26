CREATE TABLE usuario (
     id UUID PRIMARY KEY,
     nome VARCHAR(120) NOT NULL,
     email VARCHAR(255) NOT NULL,
     telefone VARCHAR(20),
     senha_hash VARCHAR(255) NOT NULL,
     perfil VARCHAR(30) NOT NULL,
     ativo BOOLEAN NOT NULL DEFAULT TRUE,
     created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
     updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,

     CONSTRAINT ck_usuario_perfil
         CHECK (
             perfil IN (
                    'TUTOR',
                    'VETERINARIO'
            )
        )
);

CREATE UNIQUE INDEX uk_usuario_email
    ON usuario (LOWER(email));