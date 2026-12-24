# LeiloesTDSat

Projeto inicial de um sistema para uma casa de leilões, desenvolvido como atividade da UC11. O código contém telas para cadastrar e listar produtos, uma classe de dados de produto e a estrutura de conexão com o banco `uc11`.

> Estado do projeto: a implementação foi fornecida em andamento. Os métodos de cadastro e listagem em `ProdutosDAO` ainda não executam operações no banco, portanto essas funcionalidades não estão concluídas.

## Tecnologias

- Java e Swing para a interface gráfica
- JDBC e MySQL/MariaDB para persistência
- NetBeans e Ant para a estrutura do projeto

## Banco de dados

O arquivo [`uc11.sql`](uc11.sql) contém a tabela `produtos` e dados de exemplo. Em uma instalação local de MySQL ou MariaDB, crie o banco `uc11` e importe esse arquivo pelo cliente SQL ou pelo MySQL Workbench.

A classe `src/conectaDAO.java` usa, no projeto original, `localhost`, usuário `root` e senha vazia. Ajuste essa conexão para as credenciais do seu ambiente antes de executar a aplicação. Não publique senhas no repositório.

## Estrutura

- `src/`: código Java e formulários do NetBeans
- `lib/`: drivers JDBC incluídos no material inicial
- `nbproject/`: configuração compartilhável do NetBeans
- `uc11.sql`: estrutura e dados iniciais do banco

Os diretórios de compilação e as configurações privadas do NetBeans são ignorados pelo Git.
