# Projeto de Inscrições para Campeonato de E-sports (Full-Stack)

Este é um projeto CRUD (Create, Read, Update, Delete) completo que simula um sistema de gestão de inscrições para um campeonato. A aplicação foi desenvolvida com uma API REST em Spring Boot e uma Single Page Application em Angular.

---

## 🚀 Tecnologias Principais

* **Back-end:** Java 21, Spring Boot 3, Spring Data JPA, PostgreSQL
* **Front-end:** Angular, TypeScript, Reactive Forms, SCSS

---

## ⚙️ Como Executar para Teste

Para testar a aplicação, ambos os servidores (back-end e front-end) precisam ser executados simultaneamente.

### Pré-requisitos
* Java (JDK) 21 ou superior
* Node.js e npm
* Angular CLI (`npm install -g @angular/cli`)
* PostgreSQL

### 1. Executando o Back-end (Servidor da API)

1.  Navegue até a pasta `backend` no seu terminal:
    ```bash
    cd backend
    ```

2.  **Configure o Banco de Dados:**
    * Crie um banco de dados no PostgreSQL (o nome padrão no projeto é `loja_jogos_db`).
    * Na pasta `src/main/resources/`, copie o arquivo `application.properties.example` e renomeie a cópia para `application.properties`.
    * Abra o novo `application.properties` e preencha com as suas credenciais do PostgreSQL (usuário e senha).

3.  **Inicie a aplicação.** A forma mais simples é executar a classe principal `ESportsBackendApplication.java` a partir da sua IDE (IntelliJ).

O servidor da API estará disponível em `http://localhost:8080`.

### 2. Executando o Front-end (Interface do Usuário)

1.  Abra um **novo terminal**.
2.  Navegue até a pasta `frontend`:
    ```bash
    cd frontend
    ```
3.  **Instale as dependências** do projeto (só é necessário na primeira vez):
    ```bash
    npm install
    ```
4.  **Inicie o servidor** de desenvolvimento do Angular:
    ```bash
    ng serve
    ```
A aplicação estará disponível no seu navegador em `http://localhost:4200`.
