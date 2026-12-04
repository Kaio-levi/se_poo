CREATE TABLE tb_contatos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    celular VARCHAR(20),
    email VARCHAR(100)
);

CREATE TABLE tb_evento (
    id SERIAL PRIMARY KEY,
    nomelocal VARCHAR(100) NOT NULL,
    endereco VARCHAR(200),
    nomeresponsavel VARCHAR(100),
    celularresponsavel VARCHAR(20),
    emailresponsavel VARCHAR(100)
);

CREATE TABLE tb_compromisso (
    id SERIAL PRIMARY KEY,
    id_contato INT NOT NULL REFERENCES tb_contatos(id),
    id_evento INT NOT NULL REFERENCES tb_evento(id),
    data VARCHAR(20) NOT NULL,
    hora VARCHAR(10) NOT NULL,
    observacao VARCHAR(255)
);
