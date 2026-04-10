# 📦 API de Estoque - Spring Boot

Projeto desenvolvido com foco em estudo de backend utilizando Java + Spring Boot, aplicando boas práticas de arquitetura, segurança e documentação.

---

## 🚀 Tecnologias utilizadas

* Java 17+
* Spring Boot
* Spring Data JPA
* Spring Security
* JWT (JSON Web Token)
* Hibernate
* Lombok
* Validation
* Swagger / OpenAPI
* Banco de dados H2 / MySQL

---

## 📌 Funcionalidades

* CRUD completo de produtos
* Paginação e ordenação
* Filtros dinâmicos
* Validação de dados
* Tratamento global de exceções
* Autenticação com JWT
* Controle de acesso por perfil (ADMIN / USER)
* Documentação interativa com Swagger

---

## 🔐 Segurança

O projeto utiliza autenticação baseada em JWT (Token):

* Login gera um token
* O token deve ser enviado no header das requisições
* Controle de acesso baseado em roles:

| Perfil | Permissões           |
| ------ | -------------------- |
| USER   | Apenas leitura (GET) |
| ADMIN  | CRUD completo        |

---

## 🧪 Como testar a aplicação

### 🔹 1. Rodar o projeto

```bash
./mvnw spring-boot:run
```

ou pela IDE.

---

### 🔹 2. Gerar token

Acesse:

```bash
GET /gerar-token
```

Copie o token retornado.

---

### 🔹 3. Autenticar no Swagger

Acesse:

```bash
http://localhost:8080/swagger-ui/index.html
```

Clique em **Authorize** e informe:

```text
Bearer SEU_TOKEN
```

---

### 🔹 4. Testar endpoints

* GET → liberado para USER e ADMIN
* POST, PUT, DELETE → apenas ADMIN

---

## 📂 Estrutura do projeto

```text
controller → endpoints da API
service → regras de negócio
repository → acesso ao banco
dto → objetos de transferência
mapper → conversão entre entidade e DTO
config → configurações (Security, Swagger)
security → JWT e filtros
```

---

## 🎯 Objetivo do projeto

Este projeto foi desenvolvido com o objetivo de:

* Consolidar conhecimentos em backend Java
* Praticar arquitetura em camadas
* Implementar segurança com JWT
* Criar uma API próxima de um cenário real de mercado

---

## 👨‍💻 Autor

Victor da Costa Almada

* Estudante de Análise e Desenvolvimento de Sistemas
* Pós-graduando em Engenharia de Produção
* Em transição de carreira para área de Tecnologia

---

## 📈 Próximos passos

* Implementar autenticação com usuários no banco
* Adicionar refresh token
* Auditoria com usuário logado (createdBy, modifiedBy)
* Deploy da aplicação

---

## 💡 Observação

Este projeto faz parte do meu processo de aprendizado contínuo em desenvolvimento backend, unindo tecnologia com minha experiência na indústria.

---
