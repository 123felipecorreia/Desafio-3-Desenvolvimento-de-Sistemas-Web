# Agência de Viagem API

API REST para gerenciamento de agência de viagens desenvolvida com Spring Boot.

## 🚀 Desafio 3 - Integração com Banco de Dados e Segurança

### ✅ Implementações Completas
- **Spring Data JPA** - Integração com banco de dados relacional
- **MySQL (XAMPP)** - Banco de dados persistente
- **Spring Security** - Autenticação e autorização
- **Autorização por Perfil** - ADMIN e USER com permissões diferentes
- **Autenticação via BD** - Usuários armazenados no MySQL

## Tecnologias Utilizadas

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- MySQL 8.0 (XAMPP)
- BCrypt (criptografia de senhas)
- Maven

## Estrutura do Projeto

```
agencia-viagem-api/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── agenciaviagem/
│                   ├── AgenciaViagemApplication.java
│                   ├── controller/
│                   ├── service/
│                   ├── model/
│                   ├── repository/
│                   └── dto/
│
├── src/main/resources/
│   ├── application.properties
│   └── data.sql
│
├── pom.xml
├── README.md
└── .gitignore
```

## Como Executar

### Pré-requisitos
1. Java 17+ instalado
2. Maven 3.6.3+ instalado
3. **XAMPP instalado com MySQL rodando na porta 3306**

### Passos
1. **Inicie o MySQL no XAMPP**
   - Abra XAMPP Control Panel
   - Clique em "Start" no MySQL

2. **Navegue até o diretório do projeto**
   ```bash
   cd agencia-viagem-api
   ```

3. **Execute a aplicação**
   ```bash
   mvn spring-boot:run
   ```

4. **A aplicação estará disponível em:** `http://localhost:8080`

### 🔑 Credenciais de Acesso

| Username | Senha | Perfil | Permissões |
|----------|-------|--------|------------|
| `admin` | `senha123` | ADMIN | Acesso total (CRUD completo) |
| `user` | `senha123` | USER | Apenas leitura (GET) |
| `felipe` | `senha123` | USER | Apenas leitura (GET) |

### 📊 Banco de Dados

- **SGBD:** MySQL 8.0
- **Host:** localhost:3306
- **Database:** agencia_viagem_db (criado automaticamente)
- **Username:** root
- **Password:** (vazio - padrão XAMPP)

**Tabelas criadas automaticamente pelo Hibernate:**
- `usuarios` - Gerenciamento de usuários e autenticação
- `destinos` - Catálogo de destinos turísticos

## Endpoints da API

### 🔐 Autenticação

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| `POST` | `/api/auth/login` | Login de usuário | Público |

### 📍 Destinos

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| `POST` | `/api/destinos` | Cadastrar novo destino | **ADMIN apenas** |
| `GET` | `/api/destinos` | Listar todos os destinos | Público |
| `GET` | `/api/destinos/{id}` | Visualizar detalhes de um destino | Público |
| `GET` | `/api/destinos/pesquisa?termo=` | Pesquisar por nome ou localização | Público |
| `PATCH` | `/api/destinos/{id}/avaliar` | Avaliar destino (nota de 1 a 5) | Público |
| `DELETE` | `/api/destinos/{id}` | Excluir destino | **ADMIN apenas** |

### 👤 Usuários

| Método | Endpoint | Descrição | Autenticação |
|--------|----------|-----------|--------------|
| `GET` | `/api/usuarios` | Listar todos os usuários | **ADMIN apenas** |
| `GET` | `/api/usuarios/{id}` | Buscar usuário por ID | **ADMIN apenas** |
| `POST` | `/api/usuarios` | Criar novo usuário | **ADMIN apenas** |
| `PUT` | `/api/usuarios/{id}` | Atualizar usuário | **ADMIN apenas** |
| `DELETE` | `/api/usuarios/{id}` | Deletar usuário | **ADMIN apenas** |
| `PATCH` | `/api/usuarios/{id}/desativar` | Desativar usuário | **ADMIN apenas** |

### 🔑 Autenticação HTTP Basic

Para endpoints protegidos, use **HTTP Basic Authentication**:
- **Username:** `admin` (para operações ADMIN)
- **Password:** `senha123`

**Exemplo no Postman/Insomnia:**
1. Aba "Authorization"
2. Tipo: "Basic Auth"
3. Username: `admin`
4. Password: `senha123`

### Exemplos de Requisições

#### 🔐 1. Login (Autenticação)
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "senha123"
}
```

**Resposta (200 OK):**
```json
{
  "message": "Login realizado com sucesso!",
  "username": "admin",
  "perfil": "ROLE_ADMIN",
  "authenticated": true
}
```

---

#### 2. Cadastrar Destino (ADMIN apenas)
```http
POST /api/destinos
Authorization: Basic admin:senha123
Content-Type: application/json

{
  "nome": "Rio de Janeiro",
  "localizacao": "Rio de Janeiro, Brasil",
  "descricao": "Cidade Maravilhosa com praias deslumbrantes",
  "preco": 1500.00,
  "atracoesTuristicas": "Cristo Redentor, Pão de Açúcar, Copacabana, Ipanema, Jardim Botânico"
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "nome": "Rio de Janeiro",
  "localizacao": "Rio de Janeiro, Brasil",
  "descricao": "Cidade Maravilhosa com praias deslumbrantes",
  "preco": 1500.00,
  "atracoesTuristicas": "Cristo Redentor, Pão de Açúcar, Copacabana, Ipanema, Jardim Botânico",
  "avaliacaoMedia": null,
  "totalAvaliacoes": 0,
  "dataCriacao": "2025-11-20T10:30:00",
  "dataAtualizacao": "2025-11-20T10:30:00"
}
```

---

#### 3. Listar Todos os Destinos (Público)
```http
GET /api/destinos
```

**Resposta (200 OK):**
```json
[
  {
    "id": 1,
    "nome": "Rio de Janeiro",
    "localizacao": "Rio de Janeiro, Brasil",
    "descricao": "Cidade Maravilhosa com praias deslumbrantes",
    "preco": 1500.00,
    "avaliacaoMedia": 4.5,
    "totalAvaliacoes": 10,
    "dataCriacao": "2025-11-20T10:30:00",
    "dataAtualizacao": "2025-11-20T10:30:00"
  }
]
```

---

#### 4. Criar Novo Usuário (ADMIN apenas)
```http
POST /api/usuarios
Authorization: Basic admin:senha123
Content-Type: application/json

{
  "username": "novouser",
  "password": "senha123",
  "email": "novouser@example.com",
  "perfil": "ROLE_USER"
}
```

**Resposta (201 Created):**
```json
{
  "id": 4,
  "username": "novouser",
  "email": "novouser@example.com",
  "perfil": "ROLE_USER",
  "ativo": true,
  "dataCriacao": "2025-11-20T15:30:00"
}
```

---

#### 5. Buscar Destino por ID (Público)
```http
GET /api/destinos/1
```

**Resposta (200 OK):** Mesmo formato do item anterior

---

#### 6. Pesquisar Destinos (Público)
```http
GET /api/destinos/pesquisa?termo=rio
```

**Resposta (200 OK):** Lista de destinos que contêm "rio" no nome ou localização

---

#### 7. Avaliar Destino (Público)
```http
PATCH /api/destinos/1/avaliar
Content-Type: application/json

{
  "nota": 5
}
```

**Resposta (200 OK):**
```json
{
  "id": 1,
  "nome": "Rio de Janeiro",
  "localizacao": "Rio de Janeiro, Brasil",
  "descricao": "Cidade Maravilhosa com praias deslumbrantes",
  "preco": 1500.00,
  "avaliacaoMedia": 4.55,
  "totalAvaliacoes": 11,
  "dataCriacao": "2025-11-20T10:30:00",
  "dataAtualizacao": "2025-11-20T11:45:00"
}
```

---

#### 8. Excluir Destino (ADMIN apenas)
```http
DELETE /api/destinos/1
Authorization: Basic admin:senha123
```

**Resposta (200 OK):**
```json
{
  "mensagem": "Destino excluído com sucesso"
}
```

### Códigos de Status HTTP

- `200 OK` - Requisição bem-sucedida
- `201 Created` - Recurso criado com sucesso
- `204 No Content` - Operação bem-sucedida sem conteúdo
- `400 Bad Request` - Dados inválidos na requisição
- `401 Unauthorized` - Autenticação necessária
- `403 Forbidden` - Sem permissão para acessar o recurso
- `404 Not Found` - Destino/Usuário não encontrado
- `500 Internal Server Error` - Erro no servidor

---

## 🔒 Segurança Implementada

### Spring Security Features
- ✅ **HTTP Basic Authentication** - Autenticação via username/password
- ✅ **BCrypt Password Encoding** - Senhas criptografadas
- ✅ **UserDetailsService** - Carregamento de usuários do banco de dados
- ✅ **Role-Based Authorization** - Controle de acesso por perfil
- ✅ **CSRF Disabled** - Para APIs REST stateless
- ✅ **Stateless Sessions** - Sem manutenção de sessão

### Perfis de Usuário
- **ROLE_ADMIN** - Acesso total (CRUD completo em destinos e usuários)
- **ROLE_USER** - Apenas leitura (GET em destinos)

### Regras de Autorização
```java
// Público (sem autenticação)
GET  /api/destinos/**
POST /api/auth/login

// ADMIN apenas
POST   /api/destinos
DELETE /api/destinos/**
ANY    /api/usuarios/**
```

---

## 📊 Estrutura de Dados

### Tabela: usuarios
| Campo | Tipo | Descrição |
|-------|------|-----------|
| id | BIGINT | ID único (PK) |
| username | VARCHAR(50) | Nome de usuário (unique) |
| password | VARCHAR(255) | Senha criptografada (BCrypt) |
| email | VARCHAR(255) | Email (unique) |
| perfil | ENUM | ROLE_ADMIN ou ROLE_USER |
| ativo | BOOLEAN | Status ativo/inativo |
| data_criacao | DATETIME | Timestamp de criação |
| data_atualizacao | DATETIME | Timestamp de atualização |

### Tabela: destinos
| Campo | Tipo | Descrição |
|-------|------|-----------|
| id | BIGINT | ID único (PK) |
| nome | VARCHAR(255) | Nome do destino |
| localizacao | VARCHAR(255) | Localização |
| descricao | TEXT | Descrição completa |
| preco | DECIMAL(10,2) | Preço do pacote |
| atracoes_turisticas | TEXT | Lista de atrações |
| avaliacao_media | DECIMAL(3,2) | Média de avaliações |
| total_avaliacoes | INTEGER | Total de avaliações |
| data_criacao | DATETIME | Timestamp de criação |
| data_atualizacao | DATETIME | Timestamp de atualização |

---

## 🎯 Dados Iniciais

A aplicação já vem com dados pré-cadastrados:

### Usuários
1. **admin** - Administrador do sistema
2. **user** - Usuário comum
3. **felipe** - Usuário comum

### Destinos
1. Rio de Janeiro - R$ 2.500,00
2. São Paulo - R$ 1.800,00
3. Salvador - R$ 2.200,00
4. Gramado - R$ 1.900,00
5. Foz do Iguaçu - R$ 2.800,00
6. Fernando de Noronha - R$ 5.500,00

## Desenvolvimento

### Arquitetura em Camadas
- **Controllers**: Camada de apresentação (REST endpoints) + Autorização
- **Services**: Camada de lógica de negócio
- **Repositories**: Camada de acesso a dados (Spring Data JPA)
- **Models**: Entidades do banco de dados (JPA Entities)
- **DTOs**: Objetos de transferência de dados
- **Config**: Configurações de segurança e inicialização

### Design Patterns Implementados
- ✅ **Repository Pattern** - Abstração de acesso a dados
- ✅ **Service Layer Pattern** - Lógica de negócio isolada
- ✅ **DTO Pattern** - Separação Request/Response
- ✅ **Dependency Injection** - Inversão de controle
- ✅ **Strategy Pattern** - UserDetailsService

---

## 📚 Documentação Adicional

- **GUIA_DE_TESTES.md** - Guia completo de testes com exemplos práticos
- **REQUIREMENTS.md** - Requisitos e dependências do projeto
- **RESUMO_PROJETO.md** - Visão geral e status do projeto

---

## 🆘 Troubleshooting

### Erro: "Could not connect to database"
**Solução:** Verifique se o MySQL do XAMPP está rodando

### Erro: 401 Unauthorized
**Solução:** Adicione HTTP Basic Auth com credenciais corretas

### Erro: 403 Forbidden
**Solução:** Você está usando USER ao invés de ADMIN. Use `admin:senha123`

### Erro: "Port 8080 already in use"
**Solução:**
```bash
# Windows - Encontrar e matar processo
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

---

## 📞 Contato

**Projeto:** Desafio 3 - Desenvolvimento de Sistemas Web  
**Tema:** Integração com Banco de Dados e Segurança  
**Data:** Novembro 2025

---

**✅ Todos os requisitos do desafio foram implementados com sucesso!**
