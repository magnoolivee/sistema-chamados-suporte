# Sistema de Chamados de Suporte a Sistemas

Projeto acadêmico de um sistema de chamados, pensado para a rotina de sustentação de sistemas: o usuário abre o chamado, o analista acompanha status, prioridade e histórico até a solução.

## ▶ Demonstração ao vivo
**https://magnoolivee.github.io/sistema-chamados-suporte/**

## 📂 Repositório
**https://github.com/magnoolivee/sistema-chamados-suporte**

## 🎬 O projeto funcionando
![Demonstração do sistema de chamados](docs/demo.svg)

## Tecnologias
Java, Spring Boot, API REST, MySQL, HTML, CSS e JavaScript.

## Funcionalidades
- Abrir chamado com título, descrição e prioridade
- Listar e filtrar chamados por status e prioridade
- Mudar status: aberto, em andamento, resolvido, fechado
- Comentar no chamado e manter histórico
- Relatório simples em SQL: chamados por status

## Banco de dados
O script inicial está em `banco/schema.sql`, com as tabelas `usuario`, `chamado` e `comentario`.

## O que estou aprendendo
Modelagem de dados, relacionamento entre tabelas, consultas SQL e organização de um sistema de suporte do zero.
