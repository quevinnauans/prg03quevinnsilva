CREATE TABLE usuario (
    id              BIGSERIAL PRIMARY KEY,
    nome            VARCHAR(120) NOT NULL,
    cpf             VARCHAR(11)  NOT NULL,
    genero          VARCHAR(30),
    data_nascimento VARCHAR(10),
    telefone        VARCHAR(20),
    email           VARCHAR(120),
    login           VARCHAR(50)  NOT NULL,
    senha           VARCHAR(100) NOT NULL,
    CONSTRAINT uk_usuario_login UNIQUE (login),
    CONSTRAINT uk_usuario_cpf   UNIQUE (cpf)
);