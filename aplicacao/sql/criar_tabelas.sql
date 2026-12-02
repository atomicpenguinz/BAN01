-- Script de criação do banco do Zoológico
-- 5 tabelas usadas pelo software: recinto, funcionario, responsabilidade_recinto, especie e animal
-- Para criar o banco:  CREATE DATABASE zoologico;  (depois rode este script dentro dele)

DROP TABLE IF EXISTS responsabilidade_recinto;
DROP TABLE IF EXISTS animal;
DROP TABLE IF EXISTS especie;
DROP TABLE IF EXISTS funcionario;
DROP TABLE IF EXISTS recinto;

CREATE TABLE recinto (
    id_recinto   INTEGER PRIMARY KEY,
    localizacao  VARCHAR(50) NOT NULL,
    capacidade   INTEGER NOT NULL
);

CREATE TABLE funcionario (
    id_funcionario  INTEGER PRIMARY KEY,
    cpf             VARCHAR(11) NOT NULL UNIQUE,
    nome            VARCHAR(100) NOT NULL,
    funcao          VARCHAR(50) NOT NULL,
    salario         NUMERIC(10,2) NOT NULL,
    telefone        VARCHAR(20)
);

CREATE TABLE especie (
    id_especie       INTEGER PRIMARY KEY,
    nomeCientifico   VARCHAR(50) NOT NULL,
    expectativaVida  INTEGER,
    habitatNatural   VARCHAR(30),
    nomePopular      VARCHAR(30)
);

CREATE TABLE animal (
    id_animal           INTEGER PRIMARY KEY,
    dataNascimento      DATE NOT NULL,
    nomeProprio         VARCHAR(50),          -- opcional
    id_especie          INTEGER NOT NULL REFERENCES especie(id_especie),
    dataEntradaRecinto  DATE NOT NULL,
    id_recinto          INTEGER NOT NULL REFERENCES recinto(id_recinto)
);

-- Relacionamento N:N entre Funcionario e Recinto
-- (a coluna se chama id_pessoa, como no dicionário de dados)
CREATE TABLE responsabilidade_recinto (
    id_pessoa   INTEGER REFERENCES funcionario(id_funcionario),
    id_recinto  INTEGER REFERENCES recinto(id_recinto),
    PRIMARY KEY (id_pessoa, id_recinto)
);
