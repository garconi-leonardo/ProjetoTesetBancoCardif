# API Bank - Cadastro de Funcionários

Projeto de teste técnico: uma API REST leve para cadastro de funcionários e um cliente web em HTML, CSS e JavaScript puro que consome a API.

## Stack

- **API:** Java 17, Spark Java, ORMLite, SQLite (em memória) e Gson
- **Cliente:** HTML, CSS e JavaScript (Fetch API)

## Estrutura

```
API/        # servidor REST
Cliente/    # página web que consome a API
```

## Endpoints

Base: `http://localhost:4567/api-bank`

| Método | Caminho | Descrição |
|---|---|---|
| POST | `/persistir-funcionario` | Cria ou atualiza um funcionário (JSON no corpo) |
| GET | `/recuperar-funcionarios` | Lista todos os funcionários |
| GET | `/recuperar-funcionario/:id` | Busca um funcionário pelo id |
| DELETE | `/remover-funcionario` | Remove o funcionário enviado no corpo |

Exemplo de corpo:

```json
{ "nome": "Maria", "idade": "30", "documento": "123.456.789-00", "cargo": { "id": 4 } }
```

## Como executar

```bash
cd API
mvn compile exec:java
```

Depois abra `Cliente/index.html` no navegador. Os dados ficam em um banco SQLite em memória e são apagados quando a API é encerrada.
