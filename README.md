# Task API - Spring Boot 3

API RESTful para gestión de tareas con Spring Boot 3.

## Tecnologías

- Java 21
- Spring Boot 3.4
- Spring Data JPA
- H2 Database
- Maven
- Lombok

## Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/tasks` | Crear tarea |
| GET | `/api/tasks` | Listar todas |
| GET | `/api/tasks/{id}` | Obtener tarea |
| PUT | `/api/tasks/{id}` | Actualizar tarea |
| DELETE | `/api/tasks/{id}` | Eliminar tarea |
| GET | `/api/tasks/paginado?page=0&size=5` | Paginación |
| GET | `/api/tasks/buscar-avanzado?title=...&completed=...` | Búsqueda avanzada |

## Cómo ejecutar

```bash
git clone https://github.com/TU_USUARIO/task-api-springboot.git
cd task-api-springboot
./mvnw spring-boot:run
