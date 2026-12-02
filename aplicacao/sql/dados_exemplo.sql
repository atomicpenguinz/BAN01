-- Dados de exemplo para testar a aplicação (rode depois do criar_tabelas.sql)

INSERT INTO recinto VALUES
 (1, 'Ala Norte', 5),
 (2, 'Ala Sul', 10),
 (3, 'Pavilhão Aquático', 30),
 (4, 'Pavilhão Aquático', 15),
 (5, 'Ala Leste', 8);

INSERT INTO funcionario VALUES
 (1, '11111111111', 'Ana Souza', 'Tratadora', 2800.00, '(47) 99999-0001'),
 (2, '22222222222', 'Bruno Lima', 'Veterinário', 7500.00, '(47) 99999-0002'),
 (3, '33333333333', 'Carla Mendes', 'Bióloga', 5200.00, '(47) 99999-0003'),
 (4, '44444444444', 'Diego Rocha', 'Tratador', 2600.00, '(47) 99999-0004'),
 (5, '55555555555', 'Elisa Prado', 'Guia', 3000.00, '(47) 99999-0005');

INSERT INTO especie VALUES
 (1, 'Panthera leo', 15, 'Savana', 'Leão'),
 (2, 'Giraffa camelopardalis', 25, 'Savana', 'Girafa'),
 (3, 'Ara ararauna', 40, 'Floresta', 'Arara-azul-e-amarela'),
 (4, 'Amphiprion ocellaris', 8, 'Recifes de coral', 'Peixe-palhaço'),
 (5, 'Arapaima gigas', 20, 'Rios amazônicos', 'Pirarucu'),
 (6, 'Myrmecophaga tridactyla', 16, 'Cerrado', 'Tamanduá-bandeira');

INSERT INTO animal VALUES
 (1, '2015-03-10', 'Simba', 1, '2018-05-01', 1),
 (2, '2016-07-22', 'Nala', 1, '2018-05-01', 1),
 (3, '2012-01-15', 'Gigi', 2, '2019-02-10', 5),
 (4, '2010-11-02', 'Blu', 3, '2017-08-20', 2),
 (5, '2021-06-30', NULL, 4, '2022-01-05', 3),
 (6, '2021-06-30', NULL, 4, '2022-01-05', 3),
 (7, '2019-09-09', 'Gigante', 5, '2020-03-15', 4),
 (8, '2018-04-04', 'Bandeira', 6, '2019-10-10', 5);

INSERT INTO responsabilidade_recinto VALUES
 (1, 1), (1, 2), (3, 3), (3, 4), (4, 5), (4, 1);
