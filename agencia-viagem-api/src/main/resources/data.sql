-- ==================================================
-- SCRIPT DE INICIALIZAÇÃO DO BANCO DE DADOS
-- Agência de Viagens API
-- ==================================================

-- ==================================================
-- USUÁRIOS PADRÃO
-- Senha para todos: "senha123" (codificada com BCrypt)
-- ==================================================

-- Admin: username=admin, password=senha123
INSERT IGNORE INTO usuarios (username, password, email, perfil, ativo, data_criacao, data_atualizacao) 
VALUES ('admin', '$2a$10$X5wFDzJwPz5JqKhF5xH0o.P5b5sTYvF3rqIk0xqLqKqLN5qZXqLqK', 'admin@agenciaviagem.com', 'ROLE_ADMIN', true, NOW(), NOW());

-- Usuário comum: username=user, password=senha123
INSERT IGNORE INTO usuarios (username, password, email, perfil, ativo, data_criacao, data_atualizacao) 
VALUES ('user', '$2a$10$X5wFDzJwPz5JqKhF5xH0o.P5b5sTYvF3rqIk0xqLqKqLN5qZXqLqK', 'user@agenciaviagem.com', 'ROLE_USER', true, NOW(), NOW());

-- Usuário comum 2: username=felipe, password=senha123
INSERT IGNORE INTO usuarios (username, password, email, perfil, ativo, data_criacao, data_atualizacao) 
VALUES ('felipe', '$2a$10$X5wFDzJwPz5JqKhF5xH0o.P5b5sTYvF3rqIk0xqLqKqLN5qZXqLqK', 'felipe@agenciaviagem.com', 'ROLE_USER', true, NOW(), NOW());


-- ==================================================
-- DESTINOS DE EXEMPLO
-- ==================================================

INSERT IGNORE INTO destinos (nome, localizacao, descricao, preco, atracoes_turisticas, avaliacao_media, total_avaliacoes, data_criacao, data_atualizacao) 
VALUES (
    'Rio de Janeiro', 
    'Rio de Janeiro, Brasil',
    'A Cidade Maravilhosa oferece praias icônicas, o famoso Cristo Redentor e uma vida noturna vibrante.',
    2500.00,
    'Cristo Redentor, Pão de Açúcar, Copacabana, Ipanema, Lapa',
    4.8,
    156,
    NOW(),
    NOW()
);

INSERT IGNORE INTO destinos (nome, localizacao, descricao, preco, atracoes_turisticas, avaliacao_media, total_avaliacoes, data_criacao, data_atualizacao) 
VALUES (
    'São Paulo', 
    'São Paulo, Brasil',
    'A capital financeira do Brasil combina cultura, gastronomia e arquitetura moderna.',
    1800.00,
    'Avenida Paulista, MASP, Parque Ibirapuera, Mercado Municipal, Beco do Batman',
    4.5,
    203,
    NOW(),
    NOW()
);

INSERT IGNORE INTO destinos (nome, localizacao, descricao, preco, atracoes_turisticas, avaliacao_media, total_avaliacoes, data_criacao, data_atualizacao) 
VALUES (
    'Salvador', 
    'Bahia, Brasil',
    'Berço da cultura afro-brasileira, com praias paradisíacas e o famoso Pelourinho.',
    2200.00,
    'Pelourinho, Elevador Lacerda, Praia do Porto da Barra, Mercado Modelo, Farol da Barra',
    4.7,
    89,
    NOW(),
    NOW()
);

INSERT IGNORE INTO destinos (nome, localizacao, descricao, preco, atracoes_turisticas, avaliacao_media, total_avaliacoes, data_criacao, data_atualizacao) 
VALUES (
    'Gramado', 
    'Rio Grande do Sul, Brasil',
    'Cidade serrana com clima europeu, famosa pelo Natal Luz e arquitetura charmosa.',
    1900.00,
    'Lago Negro, Mini Mundo, Snowland, Rua Coberta, Fábrica de Chocolate',
    4.9,
    312,
    NOW(),
    NOW()
);

INSERT IGNORE INTO destinos (nome, localizacao, descricao, preco, atracoes_turisticas, avaliacao_media, total_avaliacoes, data_criacao, data_atualizacao) 
VALUES (
    'Foz do Iguaçu', 
    'Paraná, Brasil',
    'Lar das majestosas Cataratas do Iguaçu, uma das 7 Maravilhas Naturais do Mundo.',
    2800.00,
    'Cataratas do Iguaçu, Parque das Aves, Itaipu Binacional, Marco das Três Fronteiras',
    5.0,
    427,
    NOW(),
    NOW()
);

INSERT IGNORE INTO destinos (nome, localizacao, descricao, preco, atracoes_turisticas, avaliacao_media, total_avaliacoes, data_criacao, data_atualizacao) 
VALUES (
    'Fernando de Noronha', 
    'Pernambuco, Brasil',
    'Arquipélago paradisíaco com praias de águas cristalinas e rica vida marinha.',
    5500.00,
    'Baía do Sancho, Baía dos Porcos, Mirante dos Golfinhos, Projeto Tamar',
    5.0,
    178,
    NOW(),
    NOW()
);
