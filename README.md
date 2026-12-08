# Validação e Swagger — Módulo 51 EBAC

API REST de cadastro de usuários, desenvolvida com Spring Boot.

O projeto demonstra validação de entrada, tratamento centralizado
de erros, documentação interativa e reutilização de cadastros repetidos.

## Tecnologias

- Java 25
- Spring Boot 4.2.0
- Maven
- Spring Web
- Jakarta Validation
- Springdoc OpenAPI 3.2.1 / Swagger UI

Não utiliza banco de dados ou autenticação.

## Execução

No IntelliJ:

1. Abra o projeto e sincronize o Maven.
2. Configure o JDK 25.
3. Execute a classe principal do pacote br.com.ebac.usuarios.

Também é possível executar pelo terminal, na raiz do projeto.

Git Bash ou Linux/macOS:

```bash
./mvnw spring-boot:run
```

PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

A aplicação utiliza a porta 8091 e não exige variáveis de ambiente.

## Documentação interativa

Swagger UI:

http://localhost:8091/swagger-ui.html

Documento OpenAPI em JSON:

http://localhost:8091/v3/api-docs

No Swagger, expanda POST /usuarios e utilize Try it out → Execute
para enviar requisições.

A documentação apresenta os campos, suas restrições, exemplos
e os modelos das respostas 201 e 400.

## Endpoint

POST http://localhost:8091/usuarios

Envie Content-Type: application/json.

```json
{
  "nome": "Ana",
  "idade": 30
}
```

Resposta: 201 Created.

```json
{
  "id": 1,
  "nome": "Ana",
  "idade": 30
}
```

O identificador pode variar conforme os cadastros anteriores.

## Validações

Nome:
- @NotNull: obrigatório.
- @NotBlank: não aceita texto vazio ou somente espaços.
- @Size(min = 3): exige pelo menos três caracteres.

Idade:
- @NotNull: obrigatória.
- @Positive: deve ser maior que zero.

O controller utiliza @Valid para acionar as validações
antes de chamar o serviço.

## Tratamento de erros

GlobalExceptionHandler utiliza @RestControllerAdvice,
que combina @ControllerAdvice e @ResponseBody.

Falhas de validação retornam 400 Bad Request com mensagens personalizadas.

Exemplo de entrada inválida:

```json
{
  "nome": "Al",
  "idade": 0
}
```

Resposta:

```json
{
  "mensagem": "Dados inválidos.",
  "erros": [
    "idade: A idade deve ser maior que zero.",
    "nome: O nome deve ter no mínimo 3 caracteres."
  ]
}
```

Corpo ausente, JSON malformado e falhas de conversão para os tipos
esperados também retornam 400, com mensagem personalizada.

## Requisições repetidas e idempotência

POST não garante idempotência por definição. Neste exercício,
esse comportamento foi implementado explicitamente no serviço.

Nome e idade exatamente iguais formam a chave do cadastro em memória.
Repetir essa combinação retorna o mesmo usuário e o mesmo ID,
sem criar um novo registro.

ConcurrentHashMap.computeIfAbsent realiza a criação de forma atômica
para cada chave, incluindo requisições concorrentes.

Essa identificação por nome e idade é uma simplificação didática:
pessoas diferentes podem ter o mesmo nome e a mesma idade.

Conforme solicitado pelo enunciado, o endpoint retorna 201 tanto
na criação quanto na reutilização do cadastro. Em um contrato HTTP
convencional, 201 indica criação e a reutilização poderia retornar 200.

A idempotência está no efeito da operação, não no status retornado.

Os cadastros ficam apenas em memória. Ao reiniciar a aplicação,
eles são perdidos e a sequência de identificadores recomeça.

## Estrutura

- UsuarioRequest: dados de entrada e regras de validação.
- UsuarioResponse: dados retornados no cadastro.
- UsuarioService: armazenamento em memória e controle de repetição.
- UsuarioController: endpoint POST /usuarios.
- ErroResponse: formato padronizado dos erros.
- GlobalExceptionHandler: tratamento centralizado de erros.
- OpenApiConfig: informações gerais da documentação.

## Verificações manuais realizadas

- Cadastro válido retorna 201.
- Repetir a mesma requisição preserva o ID.
- Nome com menos de três caracteres retorna 400.
- Idade zero ou negativa retorna 400.
- Idade ausente retorna 400.
- Erros retornam os campos mensagem e erros.
- Swagger apresenta campos obrigatórios, restrições e respostas.
- Cadastro e validação executados pela interface do Swagger.

## Escopo

O projeto disponibiliza somente a operação de criação de usuário,
além dos recursos de documentação automática.

Não inclui listagem, edição, exclusão ou persistência em banco de dados.