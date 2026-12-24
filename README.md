# LeiloesTDSat

Sistema para uma casa de leilões, desenvolvido nas atividades da UC11. O projeto contém telas para cadastrar, listar e vender produtos e usa o banco MySQL `uc11`.

O cadastro grava novos produtos com status `A Venda` e informa o resultado ao usuário. A consulta lista todos os produtos registrados no banco. Na tela de listagem, informe o ID de um produto disponível e clique em **Vender** para alterar seu status para `Vendido`. O botão **Consultar Vendas** abre uma tela com somente os produtos vendidos. A tela inicial do projeto é `cadastroVIEW`.

## Tecnologias

- Java e Swing para a interface gráfica
- JDBC e MySQL/MariaDB para persistência
- NetBeans e Ant para a estrutura do projeto

## Banco de dados

O arquivo [`uc11.sql`](uc11.sql) contém a tabela `produtos` e dados de exemplo. Em uma instalação local de MySQL ou MariaDB, crie o banco `uc11` e importe esse arquivo pelo cliente SQL ou pelo MySQL Workbench.

A conexão usa, por padrão, `localhost`, o banco `uc11` e o usuário `root`. Defina a senha pela variável de ambiente `LEILOES_DB_PASSWORD` antes de executar a aplicação. Se necessário, ajuste `LEILOES_DB_URL` e `LEILOES_DB_USER`. As propriedades Java `leiloes.db.url`, `leiloes.db.user` e `leiloes.db.password` também são aceitas. Não publique senhas no repositório.

O projeto usa o MySQL Connector/J 8.0.21. Para executar os testes de integração, use um banco isolado chamado `uc11_test`, importe nele `uc11.sql` e informe a URL e as credenciais pelas propriedades Java ou variáveis de ambiente.

## Estrutura

- `src/`: código Java, telas Swing e formulários do NetBeans
- `lib/`: driver JDBC usado pelo projeto
- `nbproject/`: configuração compartilhável do NetBeans
- `uc11.sql`: estrutura e dados iniciais do banco

Os diretórios de compilação e as configurações privadas do NetBeans são ignorados pelo Git.
