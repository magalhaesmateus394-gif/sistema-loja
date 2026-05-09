#  Sistema Loja

API REST desenvolvida em Java com Spring Boot para gerenciamento completo de uma loja, cobrindo produtos, vendas, funcionários, autenticação e relatórios.

---

##  Arquitetura

O projeto segue o padrão de camadas do Spring Boot:

src/main/java/com/suaLoja/
├── auth/            → Autenticação e login
├── controller/      → Endpoints HTTP (REST)
├── model/           → Entidades JPA (banco de dados)
├── repository/      → Acesso ao banco via JpaRepository
└── service/         → Regras de negócio

---

##  Funcionalidades

### Produtos
| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/produtos` | Cadastra um novo produto |
| `GET` | `/produtos` | Lista todos os produtos |
| `GET` | `/produtos/{id}` | Busca produto por ID |
| `PUT` | `/produtos/{id}` | Atualiza produto |
| `DELETE` | `/produtos/{id}` | Remove produto |

### Vendas
| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/vendas` | Registra uma venda com cálculo automático do total |
| `GET` | `/vendas` | Lista todas as vendas |
| `GET` | `/vendas/{id}` | Busca venda por ID |
| `DELETE` | `/vendas/{id}` | Remove venda |

### Funcionários
| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/funcionarios` | Cadastra funcionário |
| `GET` | `/funcionarios` | Lista todos os funcionários |
| `GET` | `/funcionarios/{id}` | Busca funcionário por ID |
| `PUT` | `/funcionarios/{id}` | Atualiza funcionário |
| `DELETE` | `/funcionarios/{id}` | Remove funcionário |

### Autenticação
| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/login` | Autentica usuário por email e senha |

### Relatórios
| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/relatorios/vendas` | Total de vendas e valor acumulado |
| `GET` | `/relatorios/estoque` | Quantidade e lista de produtos |
| `GET` | `/relatorios/salarios` | Total de funcionários e folha salarial |

---

## Destaques técnicos

- Arquitetura em camadas com **Spring Boot** (Controller → Service → Repository)
- Persistência com **Spring Data JPA** e anotações `@Entity`, `@OneToMany`, `@ManyToOne`
- Controle de perfis de acesso com **enum** (`ADMIN`, `FUNCIONARIO`)
- Cálculo automático do valor total da venda a partir dos itens (`VendaItem`)
- Tratamento de entidade não encontrada com `orElseThrow` e `RuntimeException`
- Relatórios agregados com **Java Streams** (`mapToDouble`, `sum`, `count`)

---

##  Como executar

**Pré-requisitos:** Java 17+, Maven

```bash
# Clone o repositório
git clone https://github.com/magalhaesmateus/sistema-loja.git

# Entre na pasta
cd sistema-loja

# Execute com Maven
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`

---

##  Próximos passos

- [ ] Configurar banco de dados (MySQL ou PostgreSQL)
- [ ] Implementar autenticação com JWT
- [ ] Adicionar hash de senha (BCrypt)
- [ ] Criar testes unitários com JUnit e Mockito
- [ ] Documentar endpoints com Swagger/OpenAPI

---

## Tecnologias

- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- Jakarta Persistence
