# 🚀 Personal Routine API (Ecossistema RN)

Uma API RESTful desenvolvida em **Java 21** e **Spring Boot 3** para gerenciamento inteligente da rotina pessoal (Estudos, Treinos, Alimentação e Lazer).

Este projeto foi construído como resolução do desafio da **Digital Innovation One (DIO)**: *"Crie Sua Própria API - Explore um Novo Domínio"*, focando em padrões de projeto, arquitetura limpa e infraestrutura em nuvem.

## 🧠 Diferenciais Técnicos

### 1. Arquitetura de Herança (Polimorfismo no Banco)
Utilizamos a estratégia **JOINED** do JPA (`@Inheritance(strategy = InheritanceType.JOINED)`). Isso garante um banco de dados normalizado no **PostgreSQL**, onde cada subclasse (`Estudo`, `Treino`, `Alimentacao`, `Lazer`) possui sua própria tabela, evitando colunas nulas e mantendo a integridade dos dados.

### 2. Serialização Inteligente com Jackson
A API utiliza polimorfismo também no JSON. Através das anotações `@JsonTypeInfo` e `@JsonSubTypes`, o sistema identifica automaticamente o tipo de tarefa no corpo da requisição, permitindo um único endpoint flexível para todos os tipos de atividades.

### 3. Regras de Negócio (Validation)
Implementamos validações customizadas no `TarefaService`, como a "Trava da Máquina do Tempo", que impede o agendamento de qualquer atividade em datas passadas, garantindo a consistência do planejamento.

## ☁️ Infraestrutura e Deploy (Railway)

O projeto está configurado para **Continuous Deployment (CD)** via **Railway**.
- **Ambientes:** Separados por perfis Spring (`default` para H2 local e `prod` para PostgreSQL na nuvem).
- **Banco de Dados:** PostgreSQL Gerenciado.
- **Variáveis de Ambiente:** Configuração segura de credenciais via Railway Variables, evitando exposição de senhas no código fonte.

## 🛠️ Tecnologias Utilizadas
* **Java 21** & **Spring Boot 3**
* **Spring Data JPA** & **Hibernate**
* **PostgreSQL** (Produção) / **H2 Database** (Desenvolvimento)
* **Lombok** (Produtividade)
* **Jackson** (Polimorfismo JSON)
* **Railway** (Cloud Hosting)

## 📡 Endpoints Principais

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/usuarios` | Cria um novo usuário |
| `GET` | `/api/usuarios/{id}` | Busca usuário com todas as suas tarefas |
| `POST` | `/api/tarefas` | Cria uma tarefa (Treino, Estudo, Lazer ou Alimentação) |
| `GET` | `/api/tarefas` | Lista todas as tarefas cadastradas |

## ⚙️ Como Executar Localmente

1. Clone o repositório:
   ```bash
   git clone https://github.com/CarlosssEduardo/personal-routine-api.git