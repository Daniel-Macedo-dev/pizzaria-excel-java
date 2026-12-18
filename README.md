# pizzaria-excel-java

Projeto em Java que lê os pedidos de uma pizzaria a partir de uma planilha Excel e calcula relatórios de vendas. Usa Spring Boot, Apache POI e H2.

## Estado atual

O código de leitura da planilha, os relatórios e o controller REST estão escritos, mas o projeto ainda não tem uma classe de entrada do Spring Boot (`@SpringBootApplication`). A classe `Main` só imprime uma mensagem, então os endpoints abaixo não sobem como estão. O que existe hoje é a lógica em `services` e as entidades.

## Stack

- Java 24 (`java.version` do `pom.xml`)
- Spring Boot 3.5.4 (Web, Data JPA)
- Apache POI (`poi-ooxml`) para ler o `.xlsm`
- H2 em memória
- Lombok
- Maven

## Estrutura

O projeto Maven fica na pasta `sistema-pizzaria/`. Pacote base: `com.daniel.pizzaria`.

- `entities`: `Pizza` (nome, categoria, ingredientes), `ItemPedido` e `Pedido` (data, hora, itens)
- `services`: `ExcelService` (lê `src/main/resources/DadosPizzaria.xlsm`) e `RelatorioService` (total vendido por data e por pizza)
- `controller`: `PizzaController`, em `/pizzaria`
- `exceptions`: arquivo não encontrado, formato inválido e erro de processamento

## Endpoints previstos

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/pizzaria/pedidos` | Lista os pedidos lidos da planilha |
| `GET` | `/pizzaria/relatorio/vendas-por-data` | Total vendido por data |
| `GET` | `/pizzaria/relatorio/vendas-por-pizza` | Quantidade vendida por pizza |

Para ativá-los, falta uma classe `@SpringBootApplication`; depois disso, `mvn spring-boot:run` dentro de `sistema-pizzaria/`.
