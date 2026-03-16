# ⚔️ Projeto Guilda: Gestão de Aventureiros

Este projeto é um sistema de gestão de RPG corporativo dividido em dois domínios principais: o núcleo administrativo legado (**Audit**) e o novo domínio operacional (**Aventura**).

## 🏗️ Arquitetura do Sistema

O sistema utiliza uma arquitetura multischema no PostgreSQL para garantir a separação de responsabilidades:
- **Schema `audit`**: Gerencia Organizações, Usuários e Permissões (Legado).
- **Schema `aventura`**: Gerencia Aventureiros, Missões e Participações (Expansão).

## 🛠️ Tecnologias Utilizadas

- **Backend**: Java 17, Spring Boot 3.x, Spring Data JPA, Hibernate.
- **Database**: PostgreSQL 15.
- **Frontend**: React + Vite (Axios para integração).
- **Infraestrutura**: Docker & Docker Compose.

---

## 🚀 Como Executar

### 1. Banco de Dados (Docker)
O banco de dados precisa estar rodando para que o Spring Boot consiga validar as entidades.
Na raiz do projeto, execute:

```bash
docker-compose up -d
