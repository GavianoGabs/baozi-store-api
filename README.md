# Baozi Store API

API REST da Baozi Store para cadastro de clientes, produtos e pedidos.

## Como rodar

```bash
mvn spring-boot:run
```

A API sobe em `http://localhost:8088`.

O banco é H2 em memória e é recriado a cada início.

## Endpoints

- `/api/clientes`
- `/api/produtos`
- `/api/pedidos`

Cada recurso aceita `POST`, `GET`, `GET /{id}` e `DELETE /{id}`.
