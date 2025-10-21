# Documento de Arquitetura: API ECommerce (Spring Boot)

## 1. Visão Geral

Este documento descreve a arquitetura geral e os componentes do sistema para o Projeto Final da API ECommerce. O projeto será desenvolvido em Java com Spring Boot e seguirá um padrão em camadas, separando responsabilidades em Recursos (Controllers), Serviços (Services), Repositórios (Repositories) e Entidades (Entities).

## 2. Estrutura de Camadas

O fluxo de dados seguirá o padrão:
`Requisição HTTP` -> `Controller` -> `DTO` -> `Service` -> `Repository` -> `Banco de Dados`

### 2.1. Camada de Recurso (Controllers / Resources)

Responsável por expor os endpoints da API, receber requisições HTTP, validar dados de entrada (usando DTOs) e chamar a camada de Serviço.

* **`CategoriaController.java`**
    * `POST /categorias`: Insere uma nova categoria.
    * `PUT /categorias/{id}`: Edita uma categoria existente.
* **`ProdutoController.java`**
    * `POST /produtos`: Insere um novo produto.
    * `PUT /produtos/{id}`: Edita um produto existente.
    * `GET /produtos`: Lista os produtos, exibindo suas categorias.
* **`ClienteController.java`**
    * `POST /clientes`: Insere um novo cliente.
    * `PUT /clientes/{id}`: Edita um cliente existente.
* **`PedidoController.java`**
    * `POST /pedidos`: Insere um novo pedido.
    * `PUT /pedidos/{id}`: Edita um pedido (ex: altera status).
    * `GET /pedidos/{numero}`: Lista um pedido específico, totalizando o valor.

### 2.2. Data Transfer Objects (DTOs)

Objetos utilizados para transferir dados entre as camadas, especialmente entre Controllers e Services, e para formatar o JSON das requisições e respostas.

* `CategoriaDTO.java` (Usado para request/response de Categoria).
* `ProdutoRequestDTO.java` (Recebe dados do produto e o ID da Categoria para cadastro).
* `ProdutoResponseDTO.java` (Envia dados do produto, incluindo um objeto `CategoriaDTO` aninhado).
* `ClienteRequestDTO.java` (Recebe `nome`, `email`, `cpf`, `telefone` e `cep`).
* `ClienteResponseDTO.java` (Envia dados completos do cliente, incluindo o endereço obtido via ViaCEP).
* `EnderecoViaCepDTO.java` (DTO interno para mapear a resposta JSON do serviço ViaCEP).
* `ItemPedidoRequestDTO.java` (Recebe `produto_id`, `quantidade`, `desconto`).
* `PedidoRequestDTO.java` (Recebe `cliente_id` e uma lista de `ItemPedidoRequestDTO`).
* `PedidoResponseDTO.java` (Envia dados detalhados do pedido, incluindo cliente, lista de itens e o valor total calculado).

### 2.3. Camada de Serviço (Services)

Contém a lógica de negócio principal da aplicação, orquestra as operações, validações e chama os Repositórios e serviços externos.

* **`CategoriaService.java`**
    * Implementa regras de negócio para inserir e editar Categorias.
* **`ProdutoService.java`**
    * Valida se a Categoria fornecida existe antes de inserir/associar o Produto.
    * Formata a listagem de produtos para incluir a categoria.
* **`ClienteService.java`**
    * Valida os dados do cliente (CPF, email, etc.).
    * Chama o `ViaCepService` para buscar o endereço a partir do CEP.
    * Chama o `EmailService` para notificar o cliente após inserção ou alteração.
* **`PedidoService.java`**
    * Valida se o Cliente (associado ao pedido) existe.
    * Gerencia a alteração do `StatusPedido` (Enum).
    * Processa a lista de `ItemPedidoRequestDTO`, busca os Produtos, e cria a entidade de associação `ItemPedido` (N-N), salvando `valor_venda`, `desconto` e `quantidade`.
    * Calcula o valor total de um pedido específico.
* **`ViaCepService.java` (Cliente HTTP)**
    * Componente responsável por consumir o serviço externo do ViaCEP (`https://viacep.com.br/ws/{cep}/json/`).
* **`EmailService.java` (Componente de Email)**
    * Componente para enviar emails (ex: usando Spring Boot Mail Starter) para notificar o cliente.

### 2.4. Camada de Repositório (Repositories)

Interfaces (extends `JpaRepository`) que definem o acesso aos dados (CRUD) no banco de dados.

* `CategoriaRepository.java`
* `ProdutoRepository.java`
* `ClienteRepository.java`
* `PedidoRepository.java`
* `ItemPedidoRepository.java` (Repositório para a entidade de junção N-N).

### 2.5. Camada de Domínio (Entities)

Classes Java anotadas com `@Entity` que mapeiam as tabelas do banco de dados.

* **`Categoria.java`**
    * Relacionamento `@OneToMany` com `Produto`.
* **`Produto.java`**
    * Relacionamento `@ManyToOne` com `Categoria`.
    * Relacionamento `@OneToMany` com `ItemPedido`.
* **`Cliente.java`**
    * Campos: `nome`, `email`, `cpf`, `telefone` e campos de endereço (logradouro, bairro, etc.).
    * Relacionamento `@OneToMany` com `Pedido`.
* **`Pedido.java`**
    * Relacionamento `@ManyToOne` com `Cliente`.
    * Campo `StatusPedido` (Enum).
    * Relacionamento `@OneToMany` com `ItemPedido`.
* **`ItemPedido.java`** (Entidade de Junção N-N)
    * Chave Composta (ID Pedido + ID Produto) ou ID próprio.
    * `@ManyToOne` com `Pedido`.
    * `@ManyToOne` com `Produto`.
    * Atributos: `valor_venda`, `desconto`, `quantidade`.

## 3. Componentes Auxiliares e Configuração

* **`enums/StatusPedido.java`**
    * Enum para gerenciar os status do pedido (ex: `AGUARDANDO_PAGAMENTO`, `PAGO`, `ENVIADO`, `CANCELADO`).
* **`exceptions/RestExceptionHandler.java`**
    * Classe global de tratamento de exceções anotada com `@ControllerAdvice`.
* **`exceptions/` (Pacote)**
    * Classes de exceção customizadas (ex: `RecursoNaoEncontradoException`, `ValidacaoException`, `EnumInvalidoException`) para tratar os possíveis erros da API.
* **`config/SwaggerConfig.java`**
    * Classe de configuração para habilitar e documentar a API com Swagger/OpenAPI.