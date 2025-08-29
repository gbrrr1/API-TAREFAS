# API de Tarefas (Spring Boot)

API RESTful para gerenciamento de tarefas 

## Requisitos
- JDK 17+
- Maven 3.9+

## Endpoints (base `/api/tarefas`)
- **POST /** – Criar tarefa
- **GET /** – Listar todas
- **GET /{id}** – Buscar por ID
- **PUT /{id}** – Atualizar
- **DELETE /{id}** – Remover

### Exemplo JSON (POST/PUT)
```json
{
  "nome": "Entregar relatorio",
  "dataEntrega": "2025-12-12",
  "responsavel": "Gabriel"
}
```

# Feito por Gabriel Botaro RU: 4638306
