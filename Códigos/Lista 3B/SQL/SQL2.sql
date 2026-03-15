DROP TABLE IF EXISTS pessoa;

CREATE TABLE pessoa (
codigo SERIAL PRIMARY KEY,
nome VARCHAR(50),
idade INT,
peso FLOAT
);

-- drop table pessoa;