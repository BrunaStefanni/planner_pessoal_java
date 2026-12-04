# Planner Pessoal — REST API

## 1. Descrição do projeto

O Planner Pessoal é uma aplicação desenvolvida em Java com Spring Boot, destinada à organização e gestão de tarefas pessoais, académicas e profissionais.

O projeto surgiu da evolução de uma aplicação Java executada em consola, anteriormente desenvolvida com conceitos de Programação Orientada a Objetos. Nesta nova versão, foram introduzidas uma arquitetura em camadas, uma API REST, persistência numa base de dados relacional e testes automatizados.

A aplicação permite gerir utilizadores, tarefas e subtarefas, organizar atividades por categoria, prioridade e prazo, acompanhar o progresso das tarefas e consultar estatísticas.

## 2. Objetivos

- Desenvolver uma API REST utilizando Spring Boot.
- Aplicar os princípios da Programação Orientada a Objetos.
- Implementar operações CRUD.
- Utilizar uma arquitetura organizada em camadas.
- Implementar persistência de dados com Spring Data JPA.
- Aplicar mecanismos de validação e tratamento de exceções.
- Utilizar recursos modernos da linguagem Java.
- Garantir a qualidade do código através de testes automatizados.

## 3. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 17 | Linguagem de programação |
| Spring Boot 4.2.0 | Desenvolvimento da aplicação |
| Spring MVC | Implementação da API REST |
| Spring Data JPA | Acesso e persistência de dados |
| Hibernate | Mapeamento objeto-relacional |
| H2 Database | Base de dados relacional |
| Maven | Gestão de dependências e compilação |
| Jakarta Bean Validation | Validação dos dados |
| SLF4J | Registo de eventos e avisos |
| JUnit 5 | Testes automatizados |
| Mockito | Simulação de dependências |
| MockMvc | Testes de integração da API |
| Postman | Testes manuais dos endpoints |
| Git e GitHub | Controlo de versões |
| IntelliJ IDEA | Ambiente de desenvolvimento |

## 4. Arquitetura da aplicação

O projeto utiliza uma arquitetura em camadas, permitindo a separação de responsabilidades e facilitando a manutenção, evolução e realização de testes.

```text
Cliente / Postman
        |
        v
    Controller
        |
        v
      Service
        |
        v
    Repository
        |
        v
   Base de dados H2
```

### Controller

Responsável por receber os pedidos HTTP, encaminhar as operações para os Services e devolver as respostas ao cliente através de ResponseEntity.

### Service

Responsável pela lógica de negócio, validação de regras, processamento de dados e gestão das operações transacionais.

### Repository

Responsável pela comunicação com a base de dados através do Spring Data JPA.

### Model

Contém as entidades, os enums e a interface utilizados no domínio da aplicação.

### DTO

Contém os objetos utilizados para transportar e organizar os dados devolvidos pela API.

### Exception

Responsável pelo tratamento centralizado das exceções e pela apresentação de respostas HTTP adequadas.

## 5. Estrutura do projeto

```text
planner_pessoal_java/
├── .mvn/
├── src/
│   ├── main/
│   │   ├── java/planner_pessoal/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── exception/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── PlannerPessoalApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       ├── java/planner_pessoal/
│       │   ├── integration/
│       │   ├── service/
│       │   └── PlannerPessoalApplicationTests.java
│       └── resources/
│           └── application-test.properties
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 6. Modelo de dados

A aplicação possui três entidades principais: Utilizador, Tarefa e Subtarefa.

### Utilizador

Representa o utilizador do Planner.

| Atributo | Tipo |
|---|---|
| id | Long |
| nome | String |
| email | String |

### Tarefa

Representa uma atividade que deve ser organizada e realizada.

| Atributo | Tipo |
|---|---|
| id | Long |
| nome | String |
| categoria | CategoriaTarefa |
| prazo | LocalDate |
| estado | EstadoTarefa |
| prioridade | Prioridade |
| utilizador | Utilizador |

### Subtarefa

Representa uma atividade que pode integrar uma tarefa principal.

| Atributo | Tipo |
|---|---|
| id | Long |
| nome | String |
| estado | EstadoTarefa |
| tarefa | Tarefa |

### Relacionamentos

```mermaid
erDiagram
    UTILIZADOR o|--o{ TAREFA : possui
    TAREFA o|--o{ SUBTAREFA : possui

    UTILIZADOR {
        Long id PK
        String nome
        String email
    }

    TAREFA {
        Long id PK
        String nome
        Enum categoria
        LocalDate prazo
        Enum estado
        Enum prioridade
        Long utilizador_id FK
    }

    SUBTAREFA {
        Long id PK
        String nome
        Enum estado
        Long tarefa_id FK
    }
```

Os relacionamentos permitem associar várias tarefas a um utilizador e várias subtarefas a uma tarefa principal.

## 7. Enums

Os enums permitem limitar os valores aceites pela aplicação, garantindo maior consistência dos dados.

### CategoriaTarefa

- FACULDADE
- PROJETOS
- PESSOAL
- TREINO

### EstadoTarefa

- PENDENTE
- EM_CURSO
- CONCLUIDA

### Prioridade

- BAIXA
- MEDIA
- ALTA

## 8. Programação Orientada a Objetos

### Encapsulamento

Os atributos das entidades são privados e o acesso aos dados é realizado através de métodos getters e setters.

### Abstração e polimorfismo

Foi desenvolvida a interface Concluivel, que estabelece um comportamento comum para as entidades Tarefa e Subtarefa.

```java
public interface Concluivel {
    void concluir();
}
```

As duas entidades implementam o método concluir(), permitindo trabalhar com diferentes objetos através de um contrato comum.

### Injeção de dependências

A injeção de dependências é realizada através dos construtores dos Controllers e Services, reduzindo o acoplamento entre as classes e facilitando os testes unitários.

## 9. Funcionalidades

### Gestão de utilizadores

- Criar utilizadores.
- Consultar utilizadores.
- Atualizar utilizadores.
- Eliminar utilizadores.
- Impedir o registo de emails duplicados.

### Gestão de tarefas

- Criar, consultar, atualizar e eliminar tarefas.
- Associar tarefas a utilizadores.
- Concluir tarefas.
- Filtrar tarefas por categoria e estado.
- Pesquisar tarefas pelo nome.
- Consultar tarefas por período.
- Consultar tarefas com paginação e ordenação.
- Consultar estatísticas gerais.

### Gestão de subtarefas

- Criar, consultar, atualizar e eliminar subtarefas.
- Associar subtarefas a tarefas.
- Concluir subtarefas.
- Concluir uma tarefa juntamente com as suas subtarefas.

## 10. Endpoints da API

URL base:

```text
http://localhost:8080
```

### Tarefas

| Método | Endpoint | Descrição |
|---|---|---|
| GET | /api/tarefas | Consultar todas as tarefas |
| GET | /api/tarefas/{id} | Consultar tarefa por ID |
| POST | /api/tarefas | Criar tarefa |
| PUT | /api/tarefas/{id} | Atualizar tarefa |
| DELETE | /api/tarefas/{id} | Eliminar tarefa |
| PUT | /api/tarefas/{id}/concluir | Concluir tarefa |
| GET | /api/tarefas/categoria/{categoria} | Filtrar por categoria |
| GET | /api/tarefas/estado/{estado} | Filtrar por estado |
| GET | /api/tarefas/pesquisar?nome=Java | Pesquisar pelo nome |
| GET | /api/tarefas/paginadas | Consultar tarefas paginadas |
| PUT | /api/tarefas/{id}/utilizador/{utilizadorId} | Associar utilizador |
| GET | /api/tarefas/periodo?inicio=2026-12-01&fim=2026-12-31 | Consultar por período |
| GET | /api/tarefas/estatisticas | Consultar estatísticas |

### Utilizadores

| Método | Endpoint | Descrição |
|---|---|---|
| GET | /api/utilizadores | Consultar todos os utilizadores |
| GET | /api/utilizadores/{id} | Consultar utilizador por ID |
| POST | /api/utilizadores | Criar utilizador |
| PUT | /api/utilizadores/{id} | Atualizar utilizador |
| DELETE | /api/utilizadores/{id} | Eliminar utilizador |

### Subtarefas

| Método | Endpoint | Descrição |
|---|---|---|
| GET | /api/subtarefas | Consultar todas as subtarefas |
| GET | /api/subtarefas/{id} | Consultar subtarefa por ID |
| POST | /api/subtarefas | Criar subtarefa |
| PUT | /api/subtarefas/{id} | Atualizar subtarefa |
| DELETE | /api/subtarefas/{id} | Eliminar subtarefa |
| PUT | /api/subtarefas/{id}/concluir | Concluir subtarefa |

## 11. Exemplos de utilização

### Criar um utilizador

POST /api/utilizadores

```json
{
    "nome": "Utilizador Planner",
    "email": "planner@example.com"
}
```

### Criar uma tarefa

POST /api/tarefas

```json
{
    "nome": "Estudar Java",
    "categoria": "FACULDADE",
    "prazo": "2027-01-20",
    "prioridade": "ALTA"
}
```

### Concluir uma tarefa

PUT /api/tarefas/1/concluir

### Consultar tarefas com paginação

```text
GET /api/tarefas/paginadas?page=0&size=5&sort=nome,asc
```

A numeração das páginas começa em zero.

### Consultar estatísticas

GET /api/tarefas/estatisticas

Exemplo de resposta:

```json
{
    "totalTarefas": 4,
    "tarefasPendentes": 2,
    "tarefasEmCurso": 0,
    "tarefasConcluidas": 2,
    "tarefasAtrasadas": 1,
    "tarefasPrioritarias": 2,
    "percentagemConclusao": 50.0,
    "tarefasPorCategoria": {
        "FACULDADE": 4
    }
}
```

Os valores apresentados dependem dos registos existentes na base de dados.

## 12. Códigos HTTP

| Código | Significado |
|---|---|
| 200 OK | Operação realizada com sucesso |
| 201 Created | Recurso criado |
| 204 No Content | Recurso eliminado |
| 400 Bad Request | Dados ou parâmetros inválidos |
| 404 Not Found | Recurso não encontrado |

## 13. Validação e tratamento de exceções

A aplicação utiliza Jakarta Bean Validation para garantir a validade dos dados recebidos.

Entre as anotações utilizadas encontram-se:

- @Valid
- @NotNull
- @NotBlank
- @Size

Foi implementada a exceção personalizada ResourceNotFoundException para representar recursos inexistentes.

O GlobalExceptionHandler, através de @RestControllerAdvice, centraliza o tratamento das exceções e devolve respostas HTTP adequadas.

## 14. Persistência de dados

A aplicação utiliza Spring Data JPA e Hibernate para comunicar com uma base de dados H2 em modo ficheiro.

```properties
spring.datasource.url=jdbc:h2:file:./data/plannerdb
spring.jpa.hibernate.ddl-auto=update
```

A utilização do modo ficheiro permite preservar os dados após o encerramento da aplicação.

Foram implementadas consultas derivadas, consultas personalizadas através de @Query e operações transacionais através de @Transactional.

As transações permitem garantir a consistência das operações que envolvem várias alterações na base de dados.

### Consola H2

A consola pode ser acedida através de:

```text
http://localhost:8080/h2-console
```

Configuração local de desenvolvimento:

- JDBC URL: jdbc:h2:file:./data/plannerdb
- Username: sa
- Password: deixar em branco

Esta configuração destina-se exclusivamente ao ambiente local de desenvolvimento.

## 15. Recursos modernos do Java

### Collections

Utilização de List e Map para armazenar, organizar e processar dados.

### Streams e expressões Lambda

Utilizadas para filtrar, contabilizar e agrupar tarefas, permitindo gerar estatísticas de forma declarativa.

### Optional

Utilizado nas consultas por identificador, permitindo tratar situações em que um recurso não existe.

### Generics

Implementação do tipo genérico PageResponse para reutilizar a estrutura de paginação com diferentes tipos de objetos.

### Records e DTOs

Utilização de Records para implementar objetos de transferência de dados, reduzindo a quantidade de código repetitivo.

DTOs desenvolvidos:

- EstatisticasDTO
- TarefaDTO
- PageResponse

## 16. Logging

A aplicação utiliza SLF4J para registar informações sobre as operações realizadas, avisos e informações de desenvolvimento.

São utilizados os níveis INFO, WARN e DEBUG.

Os registos da aplicação são apresentados no terminal e guardados no ficheiro:

```text
logs/planner-pessoal.log
```

## 17. Instalação e execução

### Pré-requisitos

- Java Development Kit 17.
- Ligação à Internet para a obtenção inicial das dependências Maven.
- IntelliJ IDEA ou outro ambiente de desenvolvimento Java, opcional.
- Postman, opcional.

O projeto inclui Maven Wrapper, pelo que não é necessário instalar o Maven separadamente.

### Executar no Windows

Abrir um terminal na raiz do projeto:

```powershell
.\mvnw.cmd spring-boot:run
```

### Executar no Linux ou macOS

```bash
./mvnw spring-boot:run
```

### Executar através do IntelliJ IDEA

1. Abrir a pasta do projeto.
2. Aguardar a importação das dependências Maven.
3. Configurar o JDK 17.
4. Executar a classe PlannerPessoalApplication.

A aplicação ficará disponível na porta 8080.

## 18. Testes automatizados

Foram implementados testes unitários com JUnit e Mockito e testes de integração com Spring Boot e MockMvc.

Os testes de integração utilizam uma base de dados H2 em memória, separada da base de dados principal.

### Executar os testes no Windows

```powershell
.\mvnw.cmd clean test
```

### Executar os testes no Linux ou macOS

```bash
./mvnw clean test
```

### Resultados

| Classe | Testes aprovados |
|---|---:|
| TarefaServiceTest | 8 |
| UtilizadorServiceTest | 3 |
| SubtarefaServiceTest | 3 |
| TarefaIntegrationTest | 7 |
| PlannerPessoalApplicationTests | 1 |
| Total | 22 |

Resultado da execução realizada em 4 de dezembro de 2026:

```text
Tests run: 22, Failures: 0, Errors: 0, Skipped: 0

BUILD SUCCESS
```

## 19. Justificação das escolhas tecnológicas

O Spring Boot foi escolhido por simplificar a configuração e o desenvolvimento de aplicações Java, disponibilizando mecanismos de integração com diferentes tecnologias.

A arquitetura em camadas permite separar as responsabilidades, melhorar a organização do código e facilitar a manutenção.

O Spring Data JPA reduz a necessidade de escrever manualmente operações de acesso à base de dados.

A base de dados H2 foi escolhida pela sua simplicidade, facilidade de configuração e possibilidade de utilização em modo ficheiro e em memória.

O Maven permite gerir as dependências e automatizar a compilação e execução dos testes.

O JUnit, Mockito e MockMvc permitem verificar o funcionamento da aplicação e identificar possíveis regressões.

O Git e o GitHub permitem acompanhar a evolução do projeto através do controlo de versões.

## 20. Limitações e melhorias futuras

O projeto foi desenvolvido como uma API REST para fins académicos, sem necessidade de uma interface gráfica.

Entre as possíveis evoluções encontram-se:

- Autenticação e autorização com Spring Security.
- Documentação interativa com Swagger/OpenAPI, caso ainda não esteja integrada.
- Desenvolvimento de uma interface gráfica.
- Notificações de tarefas próximas do prazo.
- Estatísticas individuais por utilizador.
- Integração com calendários externos.
- Ampliação da cobertura dos testes automatizados.

## 21. Conclusão

O desenvolvimento do Planner Pessoal permitiu consolidar conhecimentos de Java, Programação Orientada a Objetos, desenvolvimento de APIs REST, persistência de dados, arquitetura de software e testes automatizados.

A evolução de uma aplicação em consola para uma aplicação Spring Boot permitiu compreender a importância da separação de responsabilidades, da organização do código e da utilização de ferramentas profissionais de desenvolvimento.

O projeto constitui uma base para futuras evoluções, mantendo uma estrutura organizada e preparada para a introdução de novas funcionalidades.

---

Projeto individual desenvolvido no âmbito da formação de Técnico de Desenvolvimento de Software.

UC00619 — Desenvolvimento Java.


> Anotações de desenvolvimento
> [Diário de Desenvolvimento](DESENVOLVIMENTO.md).