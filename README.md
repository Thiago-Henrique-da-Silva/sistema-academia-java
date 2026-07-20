# Sistema de Gestão de Academia

Projeto desenvolvido em Java utilizando:

* Programação Orientada a Objetos (POO)
* Coleções (`List`)
* Exceções personalizadas
* Enum
* JDBC com MySQL
* `BigDecimal` para valores monetários e `LocalDate`/`LocalDateTime` para datas

## 📌 Sobre o projeto

Sistema de gerenciamento de uma academia: 
cadastro de alunos, professores e planos, controle de matrículas, aulas com limite de vagas,
inscrições e pagamentos de mensalidade.
Desenvolvido com JDBC puro, como exercício de fundamentação antes de migrar para Spring Boot.

## 📌 Estrutura do Projeto

* `dominio` — entidades e enums do sistema
* `repository` — acesso ao banco de dados (DAO)
* `service` — regras de negócio
* `exception` — exceções personalizadas
* `banco/sql` — script de criação do banco

## 📌 Funcionalidades

* Cadastro, busca, listagem e remoção de alunos e professores
* Cadastro de planos e atualização de mensalidade
* Matrícula de aluno em um plano, com alteração de status
* Aulas com controle de vagas
* Inscrição e cancelamento de inscrição em aula
* Registro de pagamento de mensalidade

## 📌 Destaque de modelagem

O valor contratado em cada matrícula é congelado no momento da matrícula,
preservando o histórico correto de faturamento mesmo após reajustes no valor do plano.

## 📌 Enums utilizados

`TipoPlano`, `StatusMatricula`, `StatusInscricao`, `FormaPagamento`, `Especialidade`

## 📌 Tecnologias

Java 25 • Maven • MySQL • Docker • DBeaver • `mysql-connector-j`

## 🚀 Como rodar

1. Execute `banco/sql/` no seu MySQL.
2. Configure usuário/senha em `Conexao.java`.
3. Abra o projeto como Maven, deixe as dependências baixarem.
4. Execute `Main.java`.

## 🚀 Melhorias futuras

* Migração para Spring Boot
* API REST
* Testes automatizados
