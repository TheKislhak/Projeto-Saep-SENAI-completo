INSERT INTO login (name, username, password)
VALUES 
('Paulo Kislhak', 'kislhak', '123456'),
('Newton Thomas', 'newtinho', 'senha123'),
('Adm', 'adm', 'adm123');

INSERT INTO produto (nome, descricao, preco_custo, preco_venda, estoque_minimo, marca, modelo, uni_medida, categoria)
VALUES
('Adubo Orgânico', 'Adubo natural para enriquecimento do solo', 25.00, 40.00, 10, 'EcoGrow', 'BIO-100', 'kg', 'Insumos Agrícolas'),
('Sementes de Milho', 'Sementes híbridas de alta produtividade', 120.00, 180.00, 5, 'AgroSeed', 'MX-500', 'saco', 'Sementes'),
('Pulverizador Elétrico', 'Pulverizador portátil recarregável de 20L', 350.00, 499.99, 2, 'SprayMax', 'PX20', 'unidade', 'Equipamentos');

INSERT INTO estoque (localizacao, quantidade, id_produto)
VALUES
('Galpão Central', 50, 8),
('Depósito Oeste', 30, 9),
('Armazém Norte', 10, 10);