 <div align="center">

# 🚀 Java — Spring Boot & REST API

**A practical Java project exploring Spring Boot, REST API development, dependency injection, HTTP methods, and CRUD operations through a Task Management API.**

![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen?logo=springboot)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-C71A36?logo=apachemaven)
![REST API](https://img.shields.io/badge/REST-API-blue)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)
![Level](https://img.shields.io/badge/Level-Beginner-blue)

**· [🇺🇸 English](#-english) · [🇧🇷 Português](#-português) · [🧭 Learning Roadmap](#-learning-roadmap--roteiro-de-estudos) ·**

</div>

---

<details open>
<summary><strong>🇺🇸 English</strong></summary>

<a id="-english"></a>

### 📖 About

This project introduces Spring Boot and REST API development using Java.

The practical implementation consists of a Task Management API that allows users to create, retrieve, update, and delete tasks through HTTP requests.

The study explores the fundamental structure of a Spring Boot application, dependency injection, controllers, services, and the communication between Java applications and external HTTP clients.

Task information is stored temporarily in an `ArrayList`, allowing the implementation of CRUD operations before introducing database persistence.

### 🎯 Topics Covered

**Spring Boot Fundamentals**
- **Spring Boot:** Understanding its purpose in simplifying Java application development.
- **Project Structure:** Organizing packages and application classes.
- **SpringApplication.run():** Starting the Spring Boot application.
- **Embedded Tomcat:** Understanding the embedded web server.
- **Application Port:** Running the application through port `8080`.

**Annotations and Dependency Injection**
- **@SpringBootApplication:** Configuring and starting the application.
- **@RestController:** Defining a REST controller.
- **@Service:** Registering a service as a Spring-managed component.
- **@GetMapping:** Mapping HTTP GET requests.
- **@PostMapping:** Mapping HTTP POST requests.
- **@PutMapping:** Mapping HTTP PUT requests.
- **@DeleteMapping:** Mapping HTTP DELETE requests.
- **@RequestBody:** Converting incoming JSON into Java objects.
- **@PathVariable:** Extracting variables from URL paths.
- **Constructor Injection:** Injecting dependencies through constructors.

**REST API and HTTP**
- **HTTP Requests:** Understanding communication between external clients and the application.
- **Endpoints:** Defining routes that expose application functionality.
- **JSON:** Receiving and returning structured data.
- **REST Client:** Testing API endpoints through HTTP requests.
- **HTTP Methods:** Understanding the purpose of GET, POST, PUT, and DELETE.

**Java Records and Data Management**
- **Records:** Representing task information using a concise data structure.
- **Long:** Working with object-based numeric identifiers.
- **ArrayList:** Storing and managing tasks in memory.
- **List.of():** Initializing a list with predefined elements.
- **ArrayList Constructor:** Creating a mutable list from an immutable list.
- **List Methods:** Using `add()`, `get()`, `set()`, `remove()`, and `size()`.

**Service Layer and CRUD Operations**
- **Service Layer:** Separating application logic from HTTP request handling.
- **Create:** Adding new tasks and generating identifiers.
- **Read:** Retrieving the task collection.
- **Update:** Locating and replacing existing tasks.
- **Delete:** Locating and removing tasks.
- **ID Comparison:** Using `equals()` to compare `Long` values.
- **Return Values:** Returning task objects and boolean results from service operations.

### 💻 Practical Examples

**Creating a Task Record**

```java
public record Tarefa(
    Long id,
    String titulo,
    String descricao,
    boolean concluida
) {
}
```

The `Tarefa` record represents the information associated with each task, including its identifier, title, description, and completion status.

**Creating a Spring Service**

```java
@Service
public class TarefaService {

    private List<Tarefa> tarefas = new ArrayList<>(
        List.of(
            new Tarefa(1L, "Estudar Java", "Revisar ArrayList", false),
            new Tarefa(2L, "Estudar Spring", "Criar Primeira API", true)
        )
    );
}
```

The `@Service` annotation registers the class as a Spring-managed component.

The service contains the task collection and the operations used to manage it.

**Constructor Dependency Injection**

```java
private final TarefaService tarefaService;

public HelloController(TarefaService tarefaService) {
    this.tarefaService = tarefaService;
}
```

Spring automatically provides the service instance to the controller through constructor injection.

This avoids manually creating the dependency using `new`.

**Creating a REST Controller**

```java
@RestController
public class HelloController {
}
```

The `@RestController` annotation identifies the class as a REST controller, allowing it to handle HTTP requests and return response data.

**GET — Retrieving Tasks**

```java
@GetMapping("/tarefas")
public List<Tarefa> listarTarefas() {
    return tarefaService.listarTarefas();
}
```

The GET endpoint retrieves the task collection and returns it as JSON.

**POST — Creating Tasks**

```java
@PostMapping("/tarefas")
public Tarefa adicionarTarefa(@RequestBody Tarefa tarefa) {
    return tarefaService.adicionarTarefa(tarefa);
}
```

The `@RequestBody` annotation converts the incoming JSON into a Java `Tarefa` object.

The service generates an identifier, adds the new task to the collection, and returns the created object.

**PUT — Updating Tasks**

```java
@PutMapping("/tarefas/{id}")
public Tarefa atualizarTarefa(
    @PathVariable Long id,
    @RequestBody Tarefa tarefa
) {
    return tarefaService.atualizarTarefa(id, tarefa);
}
```

The `@PathVariable` annotation extracts the task identifier from the URL.

The service searches for the corresponding task, creates an updated record, and replaces the existing element in the list.

**DELETE — Removing Tasks**

```java
@DeleteMapping("/tarefas/{id}")
public boolean deletarTarefa(@PathVariable Long id) {
    return tarefaService.deletarTarefa(id);
}
```

The DELETE endpoint receives an identifier and requests the service to remove the corresponding task.

The method returns `true` when the task is found and deleted, or `false` when the identifier does not exist.

### 🧠 Key Concepts

**Controller vs. Service**

The Controller handles incoming HTTP requests and returns responses.

The Service contains the application logic and performs the operations requested by the Controller.

Separating these responsibilities makes the application easier to organize and maintain.

**Dependency Injection**

Dependency Injection allows Spring to provide the objects required by other components.

Instead of manually creating dependencies, the application relies on Spring's container to manage and inject them.

**REST API and HTTP Methods**

HTTP methods define the type of operation requested by the client.

- **GET:** Retrieves information.
- **POST:** Creates new information.
- **PUT:** Updates existing information.
- **DELETE:** Removes information.

**JSON and Java Objects**

JSON is used to exchange structured data between the external client and the Java application.

Spring converts incoming JSON into Java objects and serializes returned objects into JSON responses.

**In-Memory Storage vs. Database Persistence**

The project initially uses an `ArrayList` to store tasks in memory.

This approach allows CRUD operations to be implemented without introducing database configuration.

However, the information is temporary and is lost when the application restarts.

A database integration will be introduced in a future stage.

</details>

---

<details open>
<summary><strong>🇧🇷 Português</strong></summary>

<a id="-português"></a>

### 📖 Sobre

Este projeto introduz Spring Boot e desenvolvimento de APIs REST utilizando Java.

A implementação prática consiste em uma API de Gerenciamento de Tarefas, permitindo cadastrar, consultar, atualizar e excluir tarefas por meio de requisições HTTP.

O estudo explora a estrutura fundamental de uma aplicação Spring Boot, injeção de dependências, Controllers, Services e a comunicação entre aplicações Java e clientes HTTP externos.

As informações das tarefas são armazenadas temporariamente em um `ArrayList`, permitindo implementar as operações CRUD antes de introduzir a persistência em banco de dados.

### 🎯 Conteúdos Estudados

**Fundamentos do Spring Boot**
- **Spring Boot:** Compreensão de sua finalidade na simplificação do desenvolvimento de aplicações Java.
- **Estrutura do Projeto:** Organização de pacotes e classes da aplicação.
- **SpringApplication.run():** Inicialização da aplicação Spring Boot.
- **Tomcat Embarcado:** Compreensão do servidor web integrado.
- **Porta da Aplicação:** Execução da aplicação através da porta `8080`.

**Anotações e Injeção de Dependências**
- **@SpringBootApplication:** Configuração e inicialização da aplicação.
- **@RestController:** Definição de um Controller REST.
- **@Service:** Registro de um serviço gerenciado pelo Spring.
- **@GetMapping:** Mapeamento de requisições HTTP GET.
- **@PostMapping:** Mapeamento de requisições HTTP POST.
- **@PutMapping:** Mapeamento de requisições HTTP PUT.
- **@DeleteMapping:** Mapeamento de requisições HTTP DELETE.
- **@RequestBody:** Conversão do JSON recebido em objetos Java.
- **@PathVariable:** Extração de variáveis presentes nos caminhos das URLs.
- **Injeção por Construtor:** Injeção de dependências através de construtores.

**API REST e HTTP**
- **Requisições HTTP:** Compreensão da comunicação entre clientes externos e a aplicação.
- **Endpoints:** Definição de rotas que disponibilizam funcionalidades da aplicação.
- **JSON:** Recebimento e retorno de dados estruturados.
- **REST Client:** Testes dos endpoints através de requisições HTTP.
- **Métodos HTTP:** Compreensão das funções de GET, POST, PUT e DELETE.

**Java Records e Gerenciamento de Dados**
- **Records:** Representação de informações de tarefas utilizando uma estrutura concisa.
- **Long:** Utilização de identificadores numéricos baseados em objetos.
- **ArrayList:** Armazenamento e gerenciamento de tarefas em memória.
- **List.of():** Inicialização de uma lista com elementos predefinidos.
- **Construtor ArrayList:** Criação de uma lista mutável a partir de uma lista imutável.
- **Métodos de List:** Utilização de `add()`, `get()`, `set()`, `remove()` e `size()`.

**Camada Service e Operações CRUD**
- **Camada Service:** Separação da lógica da aplicação do tratamento de requisições HTTP.
- **Create:** Adição de novas tarefas e geração de identificadores.
- **Read:** Recuperação da coleção de tarefas.
- **Update:** Localização e substituição de tarefas existentes.
- **Delete:** Localização e remoção de tarefas.
- **Comparação de IDs:** Utilização de `equals()` para comparar valores `Long`.
- **Valores de Retorno:** Retorno de objetos de tarefas e resultados booleanos nas operações do serviço.

### 💻 Exemplos Práticos

**Criando um Record Tarefa**

```java
public record Tarefa(
    Long id,
    String titulo,
    String descricao,
    boolean concluida
) {
}
```

O record `Tarefa` representa as informações associadas a cada tarefa, incluindo identificador, título, descrição e estado de conclusão.

**Criando um Service Spring**

```java
@Service
public class TarefaService {

    private List<Tarefa> tarefas = new ArrayList<>(
        List.of(
            new Tarefa(1L, "Estudar Java", "Revisar ArrayList", false),
            new Tarefa(2L, "Estudar Spring", "Criar Primeira API", true)
        )
    );
}
```

A anotação `@Service` registra a classe como um componente gerenciado pelo Spring.

O serviço contém a coleção de tarefas e as operações utilizadas para gerenciá-las.

**Injeção de Dependência por Construtor**

```java
private final TarefaService tarefaService;

public HelloController(TarefaService tarefaService) {
    this.tarefaService = tarefaService;
}
```

O Spring fornece automaticamente a instância do serviço ao Controller através da injeção por construtor.

Isso evita a necessidade de criar manualmente a dependência utilizando `new`.

**Criando um Controller REST**

```java
@RestController
public class HelloController {
}
```

A anotação `@RestController` identifica a classe como um Controller REST, permitindo receber requisições HTTP e retornar dados nas respostas.

**GET — Consultando Tarefas**

```java
@GetMapping("/tarefas")
public List<Tarefa> listarTarefas() {
    return tarefaService.listarTarefas();
}
```

O endpoint GET recupera a coleção de tarefas e a retorna em formato JSON.

**POST — Cadastrando Tarefas**

```java
@PostMapping("/tarefas")
public Tarefa adicionarTarefa(@RequestBody Tarefa tarefa) {
    return tarefaService.adicionarTarefa(tarefa);
}
```

A anotação `@RequestBody` converte o JSON recebido em um objeto Java `Tarefa`.

O serviço gera um identificador, adiciona a nova tarefa à coleção e retorna o objeto criado.

**PUT — Atualizando Tarefas**

```java
@PutMapping("/tarefas/{id}")
public Tarefa atualizarTarefa(
    @PathVariable Long id,
    @RequestBody Tarefa tarefa
) {
    return tarefaService.atualizarTarefa(id, tarefa);
}
```

A anotação `@PathVariable` extrai o identificador da tarefa presente na URL.

O serviço procura a tarefa correspondente, cria um novo record atualizado e substitui o elemento existente na lista.

**DELETE — Excluindo Tarefas**

```java
@DeleteMapping("/tarefas/{id}")
public boolean deletarTarefa(@PathVariable Long id) {
    return tarefaService.deletarTarefa(id);
}
```

O endpoint DELETE recebe um identificador e solicita ao serviço a remoção da tarefa correspondente.

O método retorna `true` quando a tarefa é encontrada e excluída, ou `false` quando o identificador não existe.

### 🧠 Conceitos Importantes

**Controller vs. Service**

O Controller recebe as requisições HTTP e retorna as respostas.

O Service concentra a lógica da aplicação e executa as operações solicitadas pelo Controller.

A separação dessas responsabilidades facilita a organização e a manutenção da aplicação.

**Injeção de Dependência**

A Injeção de Dependência permite que o Spring forneça os objetos necessários para outros componentes.

Em vez de criar dependências manualmente, a aplicação utiliza o container do Spring para gerenciar e injetar esses objetos.

**API REST e Métodos HTTP**

Os métodos HTTP definem o tipo de operação solicitado pelo cliente.

- **GET:** Consulta informações.
- **POST:** Cadastra novas informações.
- **PUT:** Atualiza informações existentes.
- **DELETE:** Remove informações.

**JSON e Objetos Java**

O JSON é utilizado para trocar dados estruturados entre o cliente externo e a aplicação Java.

O Spring converte o JSON recebido em objetos Java e serializa os objetos retornados em respostas JSON.

**Armazenamento em Memória vs. Persistência em Banco de Dados**

O projeto utiliza inicialmente um `ArrayList` para armazenar as tarefas em memória.

Essa abordagem permite implementar as operações CRUD sem introduzir configurações de banco de dados.

Entretanto, as informações são temporárias e são perdidas quando a aplicação é reiniciada.

A integração com banco de dados será introduzida em uma próxima etapa.

</details>

---

## 🛣️ Learning Roadmap / Roteiro de Estudos

<a id="-learning-roadmap--roteiro-de-estudos"></a>

### Spring Boot Fundamentals / Fundamentos do Spring Boot

- [x] Understand the purpose of Spring Boot / Compreender a finalidade do Spring Boot.
- [x] Create a Spring Boot project / Criar um projeto Spring Boot.
- [x] Understand the project structure / Compreender a estrutura do projeto.
- [x] Understand the `pom.xml` configuration / Compreender a configuração do `pom.xml`.
- [x] Run the application / Executar a aplicação.
- [x] Understand the embedded Tomcat server / Compreender o servidor Tomcat embarcado.
- [x] Understand application ports and endpoints / Compreender portas e endpoints da aplicação.

### Dependency Injection & Annotations / Injeção de Dependências e Anotações

- [x] Understand `@SpringBootApplication` / Compreender `@SpringBootApplication`.
- [x] Create a REST controller / Criar um Controller REST.
- [x] Understand `@RestController` / Compreender `@RestController`.
- [x] Understand `@Service` / Compreender `@Service`.
- [x] Implement constructor injection / Implementar injeção por construtor.
- [x] Understand request mapping annotations / Compreender as anotações de mapeamento de requisições.
- [x] Use `@RequestBody` / Utilizar `@RequestBody`.
- [x] Use `@PathVariable` / Utilizar `@PathVariable`.

### REST API & HTTP / API REST e HTTP

- [x] Understand HTTP communication / Compreender a comunicação HTTP.
- [x] Understand REST endpoints / Compreender endpoints REST.
- [x] Work with JSON requests and responses / Trabalhar com requisições e respostas JSON.
- [x] Install and configure REST Client / Instalar e configurar REST Client.
- [x] Test GET requests / Testar requisições GET.
- [x] Test POST requests / Testar requisições POST.
- [x] Test PUT requests / Testar requisições PUT.
- [x] Test DELETE requests / Testar requisições DELETE.

### Practical Implementation / Implementação Prática

- [x] Create the `Tarefa` record / Criar o record `Tarefa`.
- [x] Create the `TarefaService` class / Criar a classe `TarefaService`.
- [x] Initialize an in-memory task collection / Inicializar uma coleção de tarefas em memória.
- [x] Implement task creation / Implementar o cadastro de tarefas.
- [x] Generate task identifiers / Gerar identificadores para as tarefas.
- [x] Implement task listing / Implementar a listagem de tarefas.
- [x] Implement task updates / Implementar a atualização de tarefas.
- [x] Implement task deletion / Implementar a exclusão de tarefas.
- [x] Connect the Controller and Service layers / Conectar as camadas Controller e Service.
- [x] Test the complete CRUD workflow / Testar o fluxo CRUD completo.

---

<div align="center">

## 🚀 Next Steps / Próximos Passos

**English**

Rebuild the Task Management API using a more streamlined Spring Boot development approach. Introduce Spring Data JPA, Repository patterns, and PostgreSQL to simplify data operations and implement persistent storage.

Then explore validation, exception handling, and automated testing to improve application reliability.

**Português**

Reconstruir a API de Gerenciamento de Tarefas utilizando uma abordagem de desenvolvimento mais otimizada com Spring Boot. Introduzir Spring Data JPA, o padrão Repository e PostgreSQL para simplificar as operações com dados e implementar armazenamento persistente.

Em seguida, explorar validações, tratamento de exceções e testes automatizados para melhorar a confiabilidade da aplicação.

## 📚 Repository / Repositório

Part of the **Java-Learning-Library**, a collection of practical projects documenting the learning process from Java fundamentals to more advanced concepts.

Parte da **Java-Learning-Library**, uma coleção de projetos práticos que documentam o processo de aprendizagem, desde os fundamentos de Java até conceitos mais avançados.

**Made with ☕, curiosity, and consistency.**

**Feito com ☕, curiosidade e consistência.**

</div>
