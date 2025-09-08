# 📌 TaskAPI

API REST simples para gerenciamento de tarefas, construída com **Spring Boot** e **Maven**.  
Permite criar, listar, atualizar e excluir tarefas (**CRUD completo**).

---

## 🚀 Tecnologias
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- H2 Database (banco em memória, ideal para testes)
- Maven

---

## ⚙️ Como rodar a aplicação

### Pré-requisitos
- [Java 17+](https://adoptium.net/)
- [Maven 3.9+](https://maven.apache.org/)

### Passos
1. Clone o repositório ou baixe o projeto:
   ```bash
   git clone https://github.com/seu-usuario/taskapi.git
   cd taskapi
Rode o projeto com Maven:


mvn spring-boot:run
A API estará disponível em:

http://localhost:8080/api/tarefas
📚 Endpoints disponíveis
➕ Criar várias tarefas
POST /api/tarefas

Body (JSON):

json
[
  {
    "nome": "Desenvolvimento da API",
    "responsavel": "Guilherme ",
    "dataEntrega": "2025-12-12"
  },
  {
    "nome": "Testes Unitários",
    "responsavel": "Guilherme ",
    "dataEntrega": "2025-12-20"
  },
  {
    "nome": "Documentação",
    "responsavel": "Guilherme ",
    "dataEntrega": "2025-12-25"
  },
  {
    "nome": "Deploy em Produção",
    "responsavel": "Guilherme ",
    "dataEntrega": "2026-01-05"
  }
]
📋 Listar todas as tarefas
GET /api/tarefas

🔎 Buscar tarefa por ID
GET /api/tarefas/{id}

Exemplo:


GET /api/tarefas/1
✏️ Atualizar tarefa
PUT /api/tarefas/{id}

Body (JSON):


{
  "nome": "Deploy atualizado",
  "responsavel": "Guilherme 3461266",
  "dataEntrega": "2026-01-10"
}
❌ Excluir tarefa por ID
DELETE /api/tarefas/{id}

Resposta:


{
  "mensagem": "Tarefa com ID 1 foi deletada com sucesso!"
}
🗑️ Excluir todas as tarefas
DELETE /api/tarefas/todas

Resposta:


{
  "mensagem": "Todas as tarefas foram deletadas com sucesso!"
}

🛠️ Estrutura do projeto

taskapi/
 ├── src/
 │   ├── main/java/com/example/taskapi/
 │   │   ├── controller/   # Controllers (endpoints REST)
 │   │   ├── model/        # Entidade Tarefa
 │   │   └── repository/   # Interface de persistência
 │   └── main/resources/
 │       ├── application.properties # Configurações (ex: banco H2)
 │       └── data.sql               # (opcional) dados iniciais
 ├── pom.xml   # Dependências do Maven
 └── README.md # Documentação

🗄️ Banco de dados
O projeto usa H2 (em memória) por padrão.
Você pode acessar o console web em:


http://localhost:8080/h2-console
Configuração padrão:

JDBC URL: jdbc:h2:mem:testdb

User: sa

Password: (em branco)

✅ Testes manuais (CRUD)
Criar 4 tarefas (POST)

Listar todas (GET)

Atualizar uma tarefa (PUT)

Excluir tarefa por ID (DELETE)

Excluir todas (DELETE)

💡 Com isso você tem um CRUD completo de tarefas rodando em poucos minutos!

yaml

---

Quer que eu adicione também um **exemplo pronto de `application.properties`** com configuração do H