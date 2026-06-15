# 🚀 Spring Boot Lab - Estudos, Práticas e Deploy Cloud

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge\&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4-green?style=for-the-badge\&logo=springboot)
![MySQL](https://img.shields.io/badge/MySQL-8-blue?style=for-the-badge\&logo=mysql)
![Docker](https://img.shields.io/badge/Docker-blue?style=for-the-badge\&logo=docker)
![Kubernetes](https://img.shields.io/badge/Kubernetes-326CE5?style=for-the-badge\&logo=kubernetes)
![AWS](https://img.shields.io/badge/AWS-orange?style=for-the-badge\&logo=amazonaws)
![Google Cloud](https://img.shields.io/badge/Google_Cloud-4285F4?style=for-the-badge\&logo=googlecloud)
![JUnit5](https://img.shields.io/badge/JUnit-5-green?style=for-the-badge\&logo=junit5)
![Swagger](https://img.shields.io/badge/OpenAPI-3-green?style=for-the-badge\&logo=swagger)

> Repositório de estudos, desafios e projetos desenvolvidos durante o curso **Spring Boot 2025: Do Zero à Amazon AWS e Google Cloud**, abordando desde a criação de APIs RESTful até deploy em ambientes cloud utilizando Docker, Kubernetes, AWS e Google Cloud Platform.

---

# 📚 Sobre o Repositório

Este repositório reúne exemplos, exercícios, projetos e anotações desenvolvidos ao longo do curso.

O objetivo é consolidar conhecimentos em desenvolvimento backend moderno utilizando Java e Spring Boot, explorando desde fundamentos de APIs REST até práticas avançadas de segurança, testes automatizados, conteinerização, CI/CD e computação em nuvem.

---

# 🎯 Objetivos de Aprendizado

* Construção de APIs RESTful profissionais
* Arquitetura em camadas
* Clean Code
* Design Patterns
* Segurança com JWT
* Testes automatizados
* Persistência com JPA/Hibernate
* Versionamento de banco com Flyway
* Docker e Docker Compose
* CI/CD com GitHub Actions
* Deploy em AWS
* Deploy em Google Cloud Platform
* Kubernetes (K8s)

---

# 🏗️ Arquitetura Geral

```mermaid
graph TD

Client["Client (Web/Mobile/Postman)"]

Client --> API["Spring Boot API"]

API --> Security["Spring Security + JWT"]

Security --> Service["Business Layer"]

Service --> Repository["Spring Data JPA"]

Repository --> MySQL[(MySQL)]

API --> Swagger["Swagger / OpenAPI"]

API --> Docker["Docker"]

Docker --> AWS["AWS ECS / RDS / ECR"]

Docker --> GCP["Cloud Run / GKE / Cloud SQL"]
```

---

# 🚀 Tecnologias Estudadas

## Backend

* Java 21
* Spring Boot 3
* Spring MVC
* Spring Data JPA
* Hibernate
* Spring Security
* JWT
* Bean Validation
* Lombok

## Banco de Dados

* MySQL
* Flyway Migrations

## Testes

* JUnit 5
* Mockito
* REST Assured
* TestContainers

## APIs REST

* RESTful APIs
* Richardson Maturity Model
* Content Negotiation
* HATEOAS
* Versionamento de APIs

## Documentação

* Swagger/OpenAPI

## DevOps

* Docker
* Docker Compose
* GitHub Actions

## Cloud

### AWS

* Amazon ECS
* Amazon ECR
* Amazon RDS
* IAM

### Google Cloud

* Cloud Run
* Cloud SQL
* Artifact Registry
* GKE (Google Kubernetes Engine)

### Containers

* Kubernetes

---

# 📂 Conteúdos Desenvolvidos

## Módulo 01 - Fundamentos REST

* [x] HTTP
* [x] Request e Response
* [x] Status Codes
* [x] Verbos HTTP
* [x] Query Params
* [x] Path Params
* [x] Headers

---

## Módulo 02 - Spring Boot

* [x] Controllers
* [x] Services
* [x] Dependency Injection
* [x] Exception Handling
* [x] Validation

---

## Módulo 03 - Persistência

* [x] JPA
* [x] Hibernate
* [x] Relacionamentos
* [x] Flyway
* [x] MySQL

---

## Módulo 04 - Segurança

* [x] Spring Security
* [x] JWT
* [x] Autorização
* [x] Controle de acesso

---

## Módulo 05 - Testes

* [x] JUnit 5
* [x] Mockito
* [x] REST Assured
* [x] TestContainers

---

## Módulo 06 - Docker

* [x] Dockerfile
* [x] Docker Compose
* [x] Containers

---

## Módulo 07 - CI/CD

* [x] GitHub Actions
* [x] Build Automatizado
* [x] Deploy Automatizado

---

## Módulo 08 - Cloud

### AWS

* [x] ECS
* [x] ECR
* [x] RDS

### GCP

* [x] Cloud Run
* [x] Cloud SQL
* [x] Artifact Registry
* [x] GKE

---

# 🧪 Design Patterns Aplicados

* DTO
* Builder
* Factory
* Strategy
* Fluent Interface

---

# 📁 Estrutura do Repositório

```text
spring-boot-lab/
│
├── fundamentos-rest/
├── spring-boot/
├── spring-security-jwt/
├── jpa-hibernate/
├── flyway/
├── testes-unitarios/
├── testes-integracao/
├── docker/
├── docker-compose/
├── github-actions/
├── aws/
├── gcp/
├── kubernetes/
├── chatgpt-integration/
├── jasper-reports/
└── react-consumer/
```

---

# 📈 Progresso

* [ ] Fundamentos REST
* [ ] Spring Boot
* [ ] Spring Security
* [ ] JWT
* [ ] JPA/Hibernate
* [ ] Flyway
* [ ] Testes Unitários
* [ ] Testes Integração
* [ ] Docker
* [ ] Docker Compose
* [ ] GitHub Actions
* [ ] AWS
* [ ] GCP
* [ ] Kubernetes

---

# 🎓 Curso

Spring Boot 2025: Do Zero à Amazon AWS e Google Cloud

Principais tópicos abordados:

* Desenvolvimento de APIs RESTful
* Segurança com JWT
* Persistência com JPA/Hibernate
* Testes automatizados
* Docker e Docker Compose
* CI/CD
* AWS
* Google Cloud
* Kubernetes

---

# 👨‍💻 Autor

**Alita Kallyne**

* GitHub
* LinkedIn

---

# 📄 Licença

Este repositório tem fins educacionais e de estudo.
