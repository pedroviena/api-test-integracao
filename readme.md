# API de Usuários com Testes de Integração

Este projeto é uma API REST simples para gerenciamento de usuários, construída com Spring Boot. O foco principal é demonstrar uma suíte de testes de integração robusta utilizando **RestAssured**, **JUnit 5** e **Testcontainers** para garantir que a API funcione corretamente em um ambiente realista.

## ⚙️ Tecnologias Utilizadas

- **Spring Boot**: Framework para criação da API REST.
- **Spring Data JPA**: Para persistência de dados.
- **PostgreSQL**: Banco de dados relacional.
- **RestAssured**: Biblioteca para testes de APIs REST de forma fluente.
- **JUnit 5**: Framework para execução dos testes.
- **Testcontainers**: Para gerenciar instâncias de banco de dados (PostgreSQL) em containers Docker durante os testes.
- **Maven**: Gerenciador de dependências e build.
- **Postman**: Para documentação e testes manuais da API.

## 📁 Estrutura do Projeto

```
api-test-integracao/
├── src/
│   ├── main/
│   └── test/
├── postman/
│   └── user-api.postman_collection.json
├── README.md
└── pom.xml
```

## 🚀 Como Rodar a API

### Pré-requisitos
- Java 17 ou superior
- Maven 3.8 ou superior
- Docker (necessário apenas para rodar os testes de integração)

### Executando a Aplicação
1.  **Configure o banco de dados**:
    Para rodar a aplicação localmente, você precisa de uma instância do PostgreSQL. Configure as credenciais no arquivo `src/main/resources/application.properties`:

    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/sua_database
    spring.datasource.username=seu_usuario
    spring.datasource.password=sua_senha
    spring.jpa.hibernate.ddl-auto=update
    ```

2.  **Inicie a API**:
    Execute o seguinte comando na raiz do projeto:

    ```bash
    mvn spring-boot:run
    ```
    A API estará disponível em `http://localhost:8080`.

## ✅ Como Rodar os Testes

Os testes de integração foram projetados para serem totalmente automatizados e não requerem uma instância externa do PostgreSQL. O **Testcontainers** irá iniciar e parar um container Docker com o banco de dados automaticamente.

Execute o seguinte comando na raiz do projeto:

```bash
mvn test
```

Este comando irá:
1. Compilar o código.
2. Baixar a imagem Docker do PostgreSQL (se ainda não estiver presente).
3. Iniciar o container do PostgreSQL.
4. Executar todos os testes de integração contra a API e o banco de dados no container.
5. Parar e remover o container.

## 📖 Documentação da API

A coleção do Postman para testar a API manualmente pode ser encontrada no diretório `postman/`. Você pode importá-la diretamente no seu Postman.

### Endpoints

| Método | Endpoint         | Descrição                  |
|--------|------------------|----------------------------|
| `POST` | `/users`         | Cria um novo usuário.      |
| `GET`  | `/users/{id}`    | Busca um usuário pelo ID.  |
| `DELETE`| `/users/{id}`    | Deleta um usuário pelo ID. |

#### `POST /users`
Cria um novo usuário.

- **Request Body**:
  ```json
  {
      "name": "Nome do Usuário",
      "email": "email@usuario.com"
  }
  ```

- **Response (201 Created)**:
  ```json
  {
      "id": 1,
      "name": "Nome do Usuário",
      "email": "email@usuario.com"
  }
  ```