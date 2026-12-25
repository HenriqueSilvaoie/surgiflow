CREATE TABLE salas_cirurgia (
    id UUID PRIMARY KEY NOT NULL,
    codigo VARCHAR(30) UNIQUE NOT NULL,
    nome VARCHAR(100) NOT NULL,
    tipo_cirurgia VARCHAR(30) NOT NULL,
    tempo_higienizacao INTEGER NOT NULL,
    status_cirurgia VARCHAR(20) NOT NULL
);

CREATE TABLE