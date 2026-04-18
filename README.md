# Investment Aggregator

Uma aplicação Spring Boot para agregar e gerenciar investimentos em ações, permitindo que usuários criem contas, associem ações e consultem cotações em tempo real via API Brapi.

## 📋 Visão Geral

O Investment Aggregator é uma plataforma de backend que permite:
- **Gerenciamento de Usuários**: Criação, leitura, atualização e exclusão de usuários
- **Gerenciamento de Contas**: Associação de contas bancárias/de investimento aos usuários
- **Gerenciamento de Ações**: Cadastro e consulta de ações
- **Monitoramento de Carteira**: Associação de ações às contas do usuário
- **Integração com API Brapi**: Consulta de cotações de ações em tempo real

## 🛠️ Stack Tecnológico

### Backend
- **Java 21**: Linguagem de programação
- **Spring Boot 3.5.13**: Framework de aplicação web
- **Spring Data JPA**: Acesso a dados e ORM
- **Spring Cloud OpenFeign**: Client HTTP declarativo para integração com APIs externas
- **Validation**: Validação de DTOs com Jakarta Validation

### Banco de Dados
- **MySQL 9.6.0**: Banco de dados relacional
- **Hibernate**: JPA provider para mapeamento objeto-relacional

### Build e Deploy
- **Maven**: Gerenciador de dependências e build
- **Docker Compose**: Orquestração de containers
- **Lombok**: Redução de boilerplate com geração de getters/setters

## 📦 Estrutura do Projeto

```
investment-aggregator/
├── src/main/java/com/dev/investment_aggregator/
│   ├── InvestmentAggregatorApplication.java    # Classe principal da aplicação
│   ├── client/
│   │   └── BrapiClient.java                   # Client OpenFeign para API Brapi
│   ├── config/
│   │   └── FeignClientConfig.java             # Configuração do Feign com autenticação
│   ├── controller/
│   │   ├── UserController.java                # Endpoints de usuários
│   │   ├── AccountController.java             # Endpoints de contas
│   │   └── StockController.java               # Endpoints de ações
│   ├── entity/
│   │   ├── User.java                          # Entidade User
│   │   ├── Account.java                       # Entidade Account
│   │   ├── Stock.java                         # Entidade Stock
│   │   ├── AccountStock.java                  # Entidade de associação (muitos-para-muitos)
│   │   ├── AccountStockId.java                # ID composto de AccountStock
│   │   └── BillingAddress.java                # Entidade BillingAddress
│   ├── DTO/
│   │   ├── CreateUserDTO.java                 # DTO para criar usuário
│   │   ├── UpdateUserDTO.java                 # DTO para atualizar usuário
│   │   ├── ResponseUserDTO.java               # DTO de resposta de usuário
│   │   ├── CreateAccountDTO.java              # DTO para criar conta
│   │   ├── ResponseAccountDTO.java            # DTO de resposta de conta
│   │   ├── CreateStockDTO.java                # DTO para criar ação
│   │   ├── ResponseStockDTO.java              # DTO de resposta de ação
│   │   ├── AssociateAccountStock.java         # DTO para associar ação a conta
│   │   ├── ResponseAccountStockDTO.java       # DTO de resposta da associação
│   │   ├── ResponseBrapiDTO.java              # DTO de resposta da API Brapi
│   │   └── StockDTO.java                      # DTO de ação
│   ├── repository/
│   │   ├── UserRepository.java                # Repositório de usuários
│   │   ├── AccountRepository.java             # Repositório de contas
│   │   ├── StockRepository.java               # Repositório de ações
│   │   ├── AccountStockRepository.java        # Repositório de associações
│   │   └── BillingAddressRepository.java      # Repositório de endereços
│   └── service/
│       ├── UserService.java                   # Lógica de negócio de usuários
│       ├── AccountService.java                # Lógica de negócio de contas
│       └── StockService.java                  # Lógica de negócio de ações
├── src/main/resources/
│   └── application.properties                 # Configurações da aplicação
├── src/test/java/
│   └── com/dev/investment_aggregator/
│       ├── InvestmentAggregatorApplicationTests.java
│       └── service/
│           └── UserServiceTest.java
├── docker-compose.yml                        # Configuração Docker para MySQL
├── pom.xml                                    # Configuração Maven
└── README.md                                  # Este arquivo
```

## 🚀 Como Começar

### Pré-requisitos

- Java 21 ou superior
- Maven 3.8.9+
- Docker e Docker Compose
- MySQL 9.6.0 (ou usar Docker Compose)

### Instalação

1. **Clone o repositório**
   ```bash
   git clone https://github.com/seu-usuario/investment-aggregator.git
   cd investment-aggregator
   ```

2. **Inicie o banco de dados com Docker Compose**
   ```bash
   docker-compose up -d
   ```
   
   Isso iniciará um container MySQL com:
   - Banco de dados: `mydatabase`
   - Usuário: `myuser`
   - Senha: `secret`
   - Root password: `verysecret`
   - Porta: `3306`

3. **Configure variáveis de ambiente**
   
   Crie um arquivo `.env` ou exporte as variáveis:
   ```bash
   export TOKEN=seu_token_brapi_aqui
   export MYSQL_HOST=localhost
   ```

4. **Instale as dependências e compile**
   ```bash
   mvn clean install
   ```

5. **Inicie a aplicação**
   ```bash
   mvn spring-boot:run
   ```

   A aplicação estará disponível em `http://localhost:8080`

   **Para acessar a documentação interativa:**
   - Swagger UI: `http://localhost:8080/swagger-ui.html`
   - Especificação OpenAPI: `http://localhost:8080/v3/api-docs`

## 📊 Modelo de Dados

### Entidades Principais

#### User
- `userId`: UUID (Chave primária)
- `userName`: String (não nulo)
- `email`: String (não nulo, único)
- `password`: String (não nulo)
- `createdAt`: Instant (automático)
- `updateAt`: Instant (automático)
- Relacionamento: Um usuário pode ter múltiplas contas

#### Account
- `accountId`: UUID (Chave primária)
- `description`: String
- `userId`: UUID (Chave estrangeira)
- Relacionamento: Uma conta pertence a um usuário e pode ter múltiplas ações

#### Stock
- `stockId`: UUID (Chave primária)
- `stockCode`: String (código da ação, ex: "PETR4")
- Relacionamento: Uma ação pode estar em múltiplas contas

#### AccountStock
- ID composta por `accountId` + `stockId`
- `quantity`: Inteiro (quantidade de ações)
- `purchasePrice`: BigDecimal (preço de compra)

#### BillingAddress
- Endereço de cobrança associado à conta

## 🔌 Endpoints da API

### Usuários

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/users` | Criar novo usuário |
| GET | `/users` | Listar todos os usuários |
| GET | `/users/{userId}` | Obter usuário por ID |
| PUT | `/users/{userId}` | Atualizar usuário |
| DELETE | `/users/{userId}` | Deletar usuário |
| POST | `/users/{userId}/accounts` | Criar conta para usuário |
| GET | `/users/{userId}/accounts` | Listar contas do usuário |

### Contas e Ações

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/accounts/{accountId}/stocks` | Associar ação à conta |
| GET | `/accounts/{accountId}/stocks` | Listar ações da conta |

### Ações

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | `/stocks` | Criar nova ação |
| GET | `/stocks` | Listar todas as ações |

## 🔐 Autenticação com Bearer Token

O projeto utiliza OpenFeign para chamar a API Brapi. O token de autenticação é injetado automaticamente em todas as requisições através do `FeignClientConfig`:

```java
@Configuration
public class FeignClientConfig {

    @Value("#{environment.TOKEN}")
    private String TOKEN_SECRET;

    @Bean
    public RequestInterceptor requestInterceptor() {
        return template -> template.header("Authorization", "Bearer " + TOKEN_SECRET);
    }
}
```

**Para usar:**
1. Configure a variável de ambiente `TOKEN` com seu token Brapi
2. Ou adicione em `application.properties`:
   ```properties
   TOKEN=seu_token_aqui
   ```

## 📝 Exemplo de Uso

### Criar um usuário

```bash
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{
    "userName": "joao_silva",
    "email": "joao@example.com",
    "password": "senha123"
  }'
```

### Criar uma conta

```bash
curl -X POST http://localhost:8080/accounts \
  -H "Content-Type: application/json" \
  -d '{
    "description": "Conta XP Investimentos",
    "userId": "uuid-do-usuario"
  }'
```

### Cadastrar uma ação

```bash
curl -X POST http://localhost:8080/stocks \
  -H "Content-Type: application/json" \
  -d '{
    "stockCode": "PETR4"
  }'
```

### Obter cotação via Brapi

```bash
curl -X GET "http://localhost:8080/stocks/PETR4/quote" \
  -H "Authorization: Bearer seu_token_brapi"
```

## ⚙️ Configurações

### application.properties

O arquivo `application.properties` usa variáveis de ambiente com valores padrão:

```properties
# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update          # Atualizar schema automaticamente
spring.jpa.show-sql=true                      # Mostrar SQL no console

# DataSource - Variáveis de ambiente com fallback
spring.datasource.url=${SPRING_DATASOURCE_URL:jdbc:mysql://localhost:3306/mydatabase}
spring.datasource.username=${SPRING_DATASOURCE_USERNAME:myuser}
spring.datasource.password=${SPRING_DATASOURCE_PASSWORD:secret}

# Feign Client Timeouts
feign.client.config.default.connectTimeout=5000  # Timeout de conexão (ms)
feign.client.config.default.readTimeout=5000     # Timeout de leitura (ms)
```

### Variáveis de Ambiente

Você pode sobrescrever as configurações padrão exportando:

```bash
export SPRING_DATASOURCE_URL=jdbc:mysql://seu_host:3306/seu_db
export SPRING_DATASOURCE_USERNAME=seu_usuario
export SPRING_DATASOURCE_PASSWORD=sua_senha
```

**Ou no Docker Compose**, adicione na seção `app`:

```yaml
app:
  build: .
  container_name: myapp
  environment:
    - SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/mydatabase
    - SPRING_DATASOURCE_USERNAME=myuser
    - SPRING_DATASOURCE_PASSWORD=secret
```

### Token Brapi

O token da API Brapi pode ser configurado através da variável de ambiente `TOKEN`. Ele é automaticamente injetado em todas as requisições para a API Brapi através do `FeignClientConfig`.

## 🐳 Docker Compose

O projeto inclui um arquivo `docker-compose.yml` que orquestra a aplicação e o banco de dados MySQL.

### Executar a aplicação completa

```bash
docker-compose up
```

Isso irá:
1. Criar um container MySQL na versão 9.6.0
2. Inicializar o banco de dados `mydatabase`
3. Build e executar a aplicação Spring Boot em Java 21
4. Expor a aplicação na porta `8080`

### Arquivos Docker

- **Dockerfile**: Multi-stage build que compila a aplicação em Java 21 e gera uma imagem leve
- **docker-compose.yml**: Orquestra MySQL e a aplicação com variáveis de ambiente

## 🧪 Testes

Execute os testes com:

```bash
mvn test
```

Os testes incluem:
- `InvestmentAggregatorApplicationTests`: Testes de contexto da aplicação
- `UserServiceTest`: Testes unitários da lógica de usuários

## 🐛 Problemas Conhecidos e Soluções

### Erro: "The bean 'restClientSsl' has already been defined"

Se encontrar esse erro, adicione a seguinte configuração em `application.properties`:
```properties
spring.main.allow-bean-definition-overriding=true
```

### Erro: "NoClassDefFoundError: tools/jackson/databind/JacksonModule"

Certifique-se de que todas as dependências estão corretamente baixadas:
```bash
mvn clean dependency:resolve
mvn compile
```

## 📚 Tecnologias e Dependências

### Dependências Principais

- **Spring Boot 3.5.13**: Framework de aplicação web
  - spring-boot-starter-web
  - spring-boot-starter-data-jpa
  - spring-boot-starter-validation
  - spring-boot-starter-test

- **Spring Cloud 2025.0.1**: Ferramentas para aplicações distribuídas
  - spring-cloud-starter-openfeign: Client HTTP declarativo

- **SpringDoc OpenAPI 2.8.16**: Documentação automática via Swagger UI
  - springdoc-openapi-starter-webmvc-ui

- **MySQL Connector Java**: Driver JDBC para MySQL

- **Lombok**: Redução de boilerplate com anotações

- **Jakarta Validation API**: Validação de beans

## 🚀 Deploy

### Com Docker

1. Build da imagem:
   ```bash
   docker build -t investment-aggregator:latest .
   ```

2. Execute com docker-compose:
   ```bash
   docker-compose up
   ```

## 📖 Documentação Adicional

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [OpenFeign Documentation](https://spring.io/projects/spring-cloud-openfeign)
- [Brapi API](https://brapi.dev)
- [Jakarta Validation](https://jakarta.ee/specifications/bean-validation/)

## 👨‍💻 Autor

Desenvolvido como projeto de aprendizado e prática com Spring Boot, JPA e integração com APIs externas.

## 📄 Licença

Este projeto é fornecido sem licença específica. Sinta-se livre para usar e modificar conforme necessário.

## 🤝 Contribuição

Contribuições são bem-vindas! Por favor:
1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📞 Suporte

Para dúvidas ou problemas, abra uma issue no repositório.

---

**Última atualização:** 2026-04-18

