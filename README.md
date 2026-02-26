# 🏢 Sentinel — Corporate Backend API

**Sentinel** é uma API REST corporativa desenvolvida em Java com Spring Boot para gerenciamento seguro de usuários e dados, criada como evolução de um sistema baseado em formulários utilizado em ambiente empresarial.  
A aplicação fornece autenticação robusta, controle de acesso, validação de dados e arquitetura preparada para integração com aplicações web, mobile e serviços externos.

---

## 🎯 Objetivo

Substituir processos baseados em formulários por uma solução backend moderna, escalável e segura, permitindo:

- Centralização de dados
- Integração com múltiplos clientes
- Controle de acesso por autenticação
- Padronização de operações
- Base para futuras evoluções do sistema

---

## 🧱 Arquitetura

A aplicação segue princípios de arquitetura em camadas e boas práticas de desenvolvimento backend.

sentinel-backend/ <br/>
├── config/ → Configurações da aplicação <br/>
├── controller/ → Camada de entrada (REST) <br/>
├── service/ → Regras de negócio <br/>
├── repository/ → Acesso a dados (JPA) <br/>
├── model/ → Entidades do sistema <br/>
├── dto/ → Objetos de transferência de dados <br/>
├── security/ → Autenticação e autorização (JWT) <br/>
├── exception/ → Tratamento global de erros <br/>
└── util/ → Classes utilitárias <br/>


---

## ⚙️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- PostgreSQL
- Hibernate
- Maven
- Swagger / OpenAPI

---

## 🔐 Segurança

A API utiliza autenticação baseada em JWT (Bearer Token).

### Funcionalidades de segurança:

- Login com validação de credenciais
- Senhas criptografadas
- Proteção de endpoints
- Controle de acesso por perfil
- Autenticação stateless
- Integração com Swagger para testes autenticados

---

## 👤 Gestão de Usuários

O sistema separa conceitos de:

### 🔐 Usuário de Autenticação (AuthUser)

Responsável por:

- Email de login
- Senha criptografada
- Status de conta
- Permissões

### 👤 Dados de Usuário (User)

Responsável por:

- Informações de negócio
- Dados cadastrais
- Informações operacionais do sistema

Essa separação permite maior segurança e flexibilidade arquitetural.

---

## 📦 Funcionalidades

### 🔑 Autenticação

- Registro de usuário
- Login
- Geração de token JWT

---

### 👥 Gestão de Usuários

- Criar usuário
- Consultar usuários
- Atualizar dados
- Remover registros

---

### 📄 Validação de Dados

Utiliza Bean Validation para garantir integridade das informações recebidas.

Exemplos:

- Campos obrigatórios
- Validação de email
- Tamanho mínimo/máximo
- Formatos específicos

---

### ⚠️ Tratamento Global de Erros

A API retorna respostas padronizadas para falhas, facilitando integração com clientes.

Exemplo:

```json
{
  "timestamp": "2026-02-20T12:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Dados inválidos",
  "path": "/api/v1/users"
}
```

### 📚 Documentação da API

A documentação interativa está disponível via Swagger:

http://localhost:8080/swagger-ui.html


### Permite:

- Visualizar endpoints

- Testar requisições

- Autenticar via Bearer Token
 
- Explorar modelos de dados
 
### 🗄️ Banco de Dados

Utiliza PostgreSQL como sistema de persistência.

Principais entidades:

- AuthLogin

- User

Demais entidades específicas do domínio

### ▶️ Como Executar
Pré-requisitos

- Java 17 ou superior

- Maven

- PostgreSQL em execução

1. Clonar o repositório
git clone https://github.com/julio-cpsjr/sentinel-backend
cd sentinel-backend

2. Configurar o banco

- Editar o arquivo application.properties ou application.yml:

  spring.datasource.url=jdbc:postgresql://localhost:5432/sentinel <br/>
  spring.datasource.username=SEU_USUARIO <br/>
  spring.datasource.password=SUA_SENHA

  spring.jpa.hibernate.ddl-auto=update
  spring.jpa.show-sql=true

3. Executar a aplicação
mvn spring-boot:run

### 🔑 Fluxo de Autenticação

- Registrar usuário

- Realizar login

- Receber token JWT

- Enviar token no header:

- Authorization: Bearer `<token>`

### 🧪 Testes via Swagger

- Realizar login

- Copiar o token gerado

- Clicar em Authorize

- Inserir:

- Bearer `<token>`

### 📈 Possíveis Evoluções

A arquitetura foi projetada para suportar futuras melhorias, como:

- Controle de acesso por perfis (RBAC)

- Auditoria de ações

- Integração com front-end ou mobile

- Versionamento avançado da API

- Integração com outros serviços

- Implantação em nuvem

### 💼 Contexto de Uso

O Sentinel foi concebido como backend corporativo para substituir processos baseados em formulários, fornecendo uma base moderna para aplicações empresariais e integrações.

### 👨‍💻 Autor - Julio Cesar

Desenvolvido como projeto de portfólio profissional focado na construção de soluções backend robustas, seguras e escaláveis.
