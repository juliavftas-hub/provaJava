CREATE DATABASE if not exists `COMBATES`;

use COMBATES;

create table tipo_robos(
	id_tipo INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(30) NOT NULL UNIQUE
);

INSERT INTO tipo_robos (nome) VALUES
('Ofensivo'),
('Defensivo'),
('Equilibrado');

select * from tipo_robos;

CREATE TABLE robo (
    codigo INT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    id_tipo INT NOT NULL,
    ataque INT NOT NULL,
    defesa INT NOT NULL,
    energia INT NOT NULL DEFAULT 100,
    vitorias INT NOT NULL DEFAULT 0,
    derrotas INT NOT NULL DEFAULT 0,
    empates INT NOT NULL DEFAULT 0,
    pontos INT NOT NULL DEFAULT 0,

    FOREIGN KEY (id_tipo) REFERENCES tipo_robos(id_tipo),

    CHECK (codigo > 0),
    CHECK (TRIM(nome) <> ''),
    CHECK (ataque BETWEEN 10 AND 30),
    CHECK (defesa BETWEEN 0 AND 20),
    CHECK (energia BETWEEN 0 AND 100),
    CHECK (vitorias >= 0),
    CHECK (derrotas >= 0),
    CHECK (empates >= 0),
    CHECK (pontos >= 0)
);

CREATE TABLE combate (
    id_combate INT PRIMARY KEY AUTO_INCREMENT,
    robo1_codigo INT NOT NULL,
    robo2_codigo INT NOT NULL,
    vencedor_codigo INT,

    FOREIGN KEY (robo1_codigo) REFERENCES robo(codigo),
    FOREIGN KEY (robo2_codigo) REFERENCES robo(codigo),
    FOREIGN KEY (vencedor_codigo) REFERENCES robo(codigo)
);

select * from robo;

SELECT * FROM robo WHERE codigo IN (100, 200);