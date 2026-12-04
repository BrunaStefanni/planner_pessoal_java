# Anotações de Desenvolvimento — Planner Pessoal

Este documento reúne pequenas anotações sobre o processo de desenvolvimento do projeto, as funcionalidades implementadas, os conhecimentos adquiridos e as evidências dos testes realizados ao longo da construção da aplicação.

> Evolução do projeto

O ponto de partida foi uma aplicação Java executada em consola, com armazenamento de tarefas num ficheiro de texto.

Nesta nova versão, evoluí o projeto para uma API REST com Spring Boot, utilizando uma arquitetura em camadas e persistência de dados com H2.

> Implementação da API REST

Implementei as operações CRUD, a separação de responsabilidades entre Controller, Service e Repository e a comunicação com a base de dados através do Spring Data JPA.

Utilizei o Postman para testar os endpoints e compreender o funcionamento dos pedidos e das respostas HTTP.

![Criação de tarefa — 201 Created](imagens/tarefa.png)


> Relacionamentos e regras de negócio

Introduzi duas novas entidades, Utilizador e Subtarefa, estabelecendo relacionamentos com a entidade Tarefa.

Apliquei conceitos de Programação Orientada a Objetos, interfaces, polimorfismo e operações transacionais.

![Criação das tabelas](imagens/tabelas.png)


> Estatísticas e Java moderno

Desenvolvi um endpoint de estatísticas utilizando Collections, Streams e expressões Lambda.

Através dos métodos `filter`, `count` e `collect`, consegui contabilizar tarefas por estado, identificar atrasos, calcular a percentagem de conclusão e agrupar tarefas por categoria.

O resultado é devolvido através de um DTO implementado com um Record do Java.


> Generics, DTOs e Logging

Implementei uma estrutura genérica `PageResponse<T>` para reutilizar o formato de paginação com diferentes tipos de objetos.

Utilizei DTOs através de Records para separar os dados apresentados pela API das entidades persistidas na base de dados.

Introduzi também o SLF4J para registar operações, avisos e informações de desenvolvimento, tanto no terminal como num ficheiro de logs.


> Testes unitários

Implementei testes unitários com JUnit e Mockito para verificar isoladamente as regras de negócio dos Services.

Utilizei objetos simulados para substituir os Repositories, evitando a dependência da base de dados durante estes testes.


> Testes de integração

Implementei testes de integração com Spring Boot e MockMvc, verificando os endpoints REST, a validação dos dados, o tratamento de exceções e os códigos HTTP.

Configurei uma base de dados H2 em memória exclusiva para os testes, preservando os dados da aplicação principal.


> Validação final

Após concluir as melhorias de validação e tratamento de exceções, executei novamente todos os testes através do Maven.

### **Resultado — 04/12/2026**

```text
- 14 testes unitários aprovados.
- 7 testes de integração aprovados.
- 1 teste de contexto aprovado.
- 0 falhas.
- 0 erros.
- BUILD SUCCESS.
```


[Voltar à documentação principal](README.md)