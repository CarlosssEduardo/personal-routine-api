# 🚀 Personal Routine API (Ecossistema RN)

Uma API RESTful desenvolvida em **Java 21** e **Spring Boot 3** para gerenciamento inteligente da rotina pessoal (Estudos, Treinos, Alimentação e Lazer).

Este projeto foi construído como resolução do desafio da **Digital Innovation One (DIO)**: *"Crie Sua Própria API - Explore um Novo Domínio"*, focando em boas práticas de arquitetura de software e deploy na nuvem via Railway.

## 🧠 Diferenciais de Arquitetura

O coração desta API é a modelagem de domínio utilizando a estratégia de Herança **JOINED** do JPA (`@Inheritance(strategy = InheritanceType.JOINED)`).

Em vez de criar uma tabela "gigante" com dados nulos, o sistema possui uma superclasse `Tarefa` e tabelas filhas específicas (`Estudo`, `Treino`, `Alimentacao`, `Lazer`). O Spring Boot gerencia o **Polimorfismo** automaticamente utilizando anotações nativas do Jackson (`@JsonTypeInfo` e `@JsonSubTypes`), permitindo que a API receba e retorne diferentes tipos de tarefas no mesmo endpoint de forma elegante.

## 🛠️ Tecnologias Utilizadas
* **Java 21**
* **Spring Boot 3** (Web, Data JPA)
* **PostgreSQL** (Produção via Railway)
* **H2 Database** (Desenvolvimento/Testes)
* **Lombok**
* **Maven**

## ⚙️ Como Executar Localmente

1. Clone o repositório:
   ```bash
   git clone [https://github.com/CarlosssEduardo/personal-routine-api.git)