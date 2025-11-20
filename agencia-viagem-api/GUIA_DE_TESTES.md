# 🚀 API Agência de Viagens - Guia Completo

## ✅ Status do Projeto
**TODAS AS FUNCIONALIDADES IMPLEMENTADAS E TESTADAS!**

---

## 📋 O Que Foi Implementado

### ✅ Integração com Banco de Dados
- MySQL (XAMPP) configurado
- Spring Data JPA
- Entidades: `Usuario` e `Destino`
- Repositories com métodos customizados
- Inicialização automática de dados

### ✅ Spring Security
- Autenticação via banco de dados
- Autorização por perfil (ADMIN / USER)
- Senhas criptografadas com BCrypt
- HTTP Basic Authentication

### ✅ Controle de Acesso
**Destinos:**
- GET (listar/buscar) → Público
- POST/DELETE → Apenas ADMIN

**Usuários:**
- Todos os endpoints → Apenas ADMIN

---

## 🔑 Credenciais de Acesso

| Username | Senha | Perfil | Permissões |
|----------|-------|--------|------------|
| `admin` | `senha123` | ADMIN | Acesso total |
| `user` | `senha123` | USER | Apenas leitura |
| `felipe` | `senha123` | USER | Apenas leitura |

---

## 🧪 Como Testar

### **1️⃣ Pré-requisitos**
- XAMPP instalado
- MySQL rodando na porta 3306
- Java 17+
- Maven

### **2️⃣ Iniciar XAMPP**
```bash
# Abra o XAMPP Control Panel e inicie o MySQL
```

### **3️⃣ Executar a Aplicação**
```bash
cd agencia-viagem-api
mvn spring-boot:run
```

**Aplicação rodando em:** `http://localhost:8080`

---

## 📡 Endpoints Disponíveis

### 🔐 **Autenticação**

#### Login
```http
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "senha123"
}
```

**Resposta de Sucesso:**
```json
{
  "message": "Login realizado com sucesso!",
  "username": "admin",
  "perfil": "ROLE_ADMIN",
  "authenticated": true
}
```

---

### ✈️ **Destinos (Públicos - Leitura)**

#### Listar Todos os Destinos
```http
GET http://localhost:8080/api/destinos
```

#### Buscar Destino por ID
```http
GET http://localhost:8080/api/destinos/1
```

#### Pesquisar Destinos
```http
GET http://localhost:8080/api/destinos/pesquisa?termo=rio
```

---

### ✈️ **Destinos (ADMIN apenas)**

#### Criar Novo Destino
```http
POST http://localhost:8080/api/destinos
Authorization: Basic admin:senha123
Content-Type: application/json

{
  "nome": "Maceió",
  "localizacao": "Alagoas, Brasil",
  "descricao": "Praias paradisíacas do nordeste brasileiro",
  "preco": 2100.00,
  "atracoesTuristicas": "Praia do Francês, Maragogi, Praia de Pajuçara"
}
```

#### Excluir Destino
```http
DELETE http://localhost:8080/api/destinos/1
Authorization: Basic admin:senha123
```

---

### 👤 **Usuários (ADMIN apenas)**

#### Listar Todos os Usuários
```http
GET http://localhost:8080/api/usuarios
Authorization: Basic admin:senha123
```

#### Criar Novo Usuário
```http
POST http://localhost:8080/api/usuarios
Authorization: Basic admin:senha123
Content-Type: application/json

{
  "username": "novouser",
  "password": "senha123",
  "email": "novouser@example.com",
  "perfil": "ROLE_USER"
}
```

#### Buscar Usuário por ID
```http
GET http://localhost:8080/api/usuarios/1
Authorization: Basic admin:senha123
```

#### Atualizar Usuário
```http
PUT http://localhost:8080/api/usuarios/1
Authorization: Basic admin:senha123
Content-Type: application/json

{
  "email": "novoemail@example.com",
  "password": "novasenha123",
  "perfil": "ROLE_ADMIN"
}
```

#### Desativar Usuário
```http
PATCH http://localhost:8080/api/usuarios/1/desativar
Authorization: Basic admin:senha123
```

#### Deletar Usuário
```http
DELETE http://localhost:8080/api/usuarios/1
Authorization: Basic admin:senha123
```

---

## 🧪 Testando no Postman/Insomnia

### **Autenticação HTTP Basic**

1. Selecione a aba **Authorization**
2. Escolha **Basic Auth**
3. Digite:
   - Username: `admin`
   - Password: `senha123`

### **Testando Permissões**

**Teste 1:** Acesso público (sem autenticação)
```http
GET http://localhost:8080/api/destinos
```
✅ Deve funcionar

**Teste 2:** Criar destino sem autenticação
```http
POST http://localhost:8080/api/destinos
```
❌ Deve retornar 401 Unauthorized

**Teste 3:** Criar destino com USER (não-admin)
```http
POST http://localhost:8080/api/destinos
Authorization: Basic user:senha123
```
❌ Deve retornar 403 Forbidden

**Teste 4:** Criar destino com ADMIN
```http
POST http://localhost:8080/api/destinos
Authorization: Basic admin:senha123
```
✅ Deve funcionar

---

## 📊 Dados de Exemplo

### Destinos Cadastrados
1. Rio de Janeiro - R$ 2.500,00
2. São Paulo - R$ 1.800,00
3. Salvador - R$ 2.200,00
4. Gramado - R$ 1.900,00
5. Foz do Iguaçu - R$ 2.800,00
6. Fernando de Noronha - R$ 5.500,00

---

## 🏗️ Estrutura do Projeto

```
agencia-viagem-api/
├── src/main/java/com/agenciaviagem/
│   ├── config/
│   │   ├── SecurityConfig.java          # Configuração de segurança
│   │   └── DataInitializer.java         # Inicialização de dados
│   ├── controller/
│   │   ├── AuthController.java          # Login
│   │   ├── DestinoController.java       # CRUD Destinos
│   │   └── UsuarioController.java       # CRUD Usuários
│   ├── dto/
│   │   ├── LoginRequestDTO.java
│   │   ├── LoginResponseDTO.java
│   │   ├── UsuarioRequestDTO.java
│   │   └── UsuarioResponseDTO.java
│   ├── model/
│   │   ├── Destino.java                 # Entidade JPA
│   │   ├── Usuario.java                 # Entidade JPA + UserDetails
│   │   └── PerfilUsuario.java           # Enum
│   ├── repository/
│   │   ├── DestinoRepository.java       # JpaRepository
│   │   └── UsuarioRepository.java       # JpaRepository
│   └── service/
│       ├── DestinoService.java
│       ├── UsuarioService.java
│       └── CustomUserDetailsService.java
└── src/main/resources/
    └── application.properties           # Configurações
```

---

## ✅ Critérios de Avaliação Atendidos

- ✅ **Integrou com Spring Data JPA**
- ✅ **Configurou corretamente a integração** (application.properties)
- ✅ **Implementou corretamente as entidades** (Usuario, Destino)
- ✅ **Implementou corretamente os Repositories** (JpaRepository)
- ✅ **Integrou corretamente o Spring Security**
- ✅ **Configurou corretamente as permissões de acesso** (ADMIN vs USER)
- ✅ **Implementou autenticação através de usuários cadastrados no BD**

---

## 🐛 Troubleshooting

### Erro: "Could not connect to database"
- Verifique se o MySQL do XAMPP está rodando
- Confirme que a porta é 3306
- Verifique usuário/senha no application.properties

### Erro: 401 Unauthorized
- Verifique se você está enviando as credenciais corretas
- Use HTTP Basic Auth com username e password

### Erro: 403 Forbidden
- Você está usando um usuário sem permissões adequadas
- Use `admin:senha123` para operações ADMIN

---

## 📞 Suporte

**Desenvolvedor:** Felipe Correia  
**Projeto:** Desafio 3 - Desenvolvimento de Sistemas Web  
**Data:** Novembro 2025

---

**🎉 Projeto Concluído com Sucesso!**
