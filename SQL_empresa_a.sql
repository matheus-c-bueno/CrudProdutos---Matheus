-- Banco de dados do CRUD de produtos da Empresa_A
create database if not exists empresa_a;
use empresa_a;

create table if not exists produto (
    id int not null auto_increment,
    codigo varchar(10) not null,
    descricao varchar(100) not null,
    preco decimal(10,2) not null,
    estoque int not null,
    primary key (id),
    unique (codigo)
);

insert into produto(codigo, descricao, preco, estoque) values
('PRD-001', 'Engrenagem helicoidal Z20', 37.50, 120),
('PRD-002', 'Eixo de transmissão 40 mm', 89.90, 35),
('PRD-003', 'Rolamento 6205', 18.90, 300),
('PRD-004', 'Correia em V A-42', 24.00, 80);

select * from produto;