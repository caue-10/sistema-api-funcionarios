# Sistema API - Gestão de Funcionários

API REST desenvolvida em **Java + Spring Boot** para o desafio de código do bootcamp de Java da **DIO (Digital Innovation One)**, com foco na aplicação prática de **Design Patterns**.

O projeto implementa um CRUD completo de funcionários, evoluído com cinco padrões de projeto clássicos: **Singleton**, **Strategy**, **Builder**, **Chain of Responsibility** e **Facade**.

## Tecnologias

- Java 17+
- Spring Boot (Web, Data JPA, Validation)
- H2 Database (em memória)
- Maven

## Como rodar

```bash
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080`. O console do banco H2 fica disponível em `http://localhost:8080/h2-console`.

## Modelo de dados

**Funcionario**
| Campo | Tipo | Regra |
|---|---|---|
| matricula | Integer | identificador único |
| nome | String | obrigatório |
| cargo | String | ESTAGIARIO, ANALISTA, GERENTE ou DIRETOR |
| salario | Double | maior que zero |
| idade | Integer | mínimo 18 anos |

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| GET | `/funcionarios` | Lista todos os funcionários |
| GET | `/funcionarios/{matricula}` | Busca um funcionário por matrícula |
| POST | `/funcionarios` | Cadastra um funcionário |
| PUT | `/funcionarios/{matricula}` | Atualiza um funcionário |
| DELETE | `/funcionarios/{matricula}` | Remove um funcionário |
| GET | `/funcionarios/{matricula}/bonus` | Calcula o bônus (Strategy) |
| POST | `/funcionarios/builder` | Cadastra usando o Builder |
| POST | `/funcionarios/contratar` | Fluxo completo via Facade |

### Exemplo de requisição

```json
POST /funcionarios/contratar
{
  "matricula": 3,
  "nome": "João",
  "cargo": "DIRETOR",
  "salario": 15000.0,
  "idade": 40
}
```

## Design Patterns aplicados

### 1. Singleton — `service/singleton/RegrasEmpresa.java`

Garante uma única instância de configurações globais da empresa (idade mínima de contratação, salário mínimo) reaproveitada por todos os validadores, em vez de valores fixos espalhados pelo código. O construtor é privado e o acesso acontece via `getInstance()`.

### 2. Strategy — `service/strategy/`

Cada cargo (Estagiário, Analista, Gerente, Diretor) tem sua própria regra de cálculo de bônus, implementando a interface comum `BonusStrategy`. A `BonusStrategyFactory` escolhe a estratégia certa em tempo de execução, conforme o cargo do funcionário — sem precisar de um bloco gigante de `if/else` no service.

### 3. Builder — `service/builder/FuncionarioBuilder.java`

Permite montar um `Funcionario` passo a passo, de forma legível e encadeada (`.comNome(...).comCargo(...).build()`), em vez de um construtor com vários parâmetros posicionais difíceis de entender à primeira vista.

### 4. Chain of Responsibility — `service/chain/`

As validações de cadastro (nome, idade, salário, cargo) são organizadas como uma corrente de responsabilidades independentes (`NomeValidator`, `IdadeValidator`, `SalarioValidator`, `CargoValidator`), cada uma cuidando de uma única regra e repassando adiante se passar. Isso evita um método de validação monolítico e facilita adicionar novas regras no futuro.

### 5. Facade — `facade/FuncionarioFacade.java`

Unifica o fluxo de contratação (montar com Builder → validar com Chain → salvar → calcular bônus com Strategy) atrás de um único método (`contratarFuncionario`), escondendo a complexidade de orquestrar quatro padrões diferentes do Controller.

## Autor

Cauê — desenvolvido durante o bootcamp de Java da DIO.
