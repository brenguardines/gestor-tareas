# Gestor de Tareas – API REST con Spring Boot

## Descripción

API RESTful desarrollada en *Java + Spring Boot*, que permite gestionar tareas mediante operaciones CRUD.  
Incluye documentación automática con *Swagger UI*, validaciones, manejo global de errores y persistencia en memoria.

---

## Tecnologías utilizadas

- Java 17
- Spring Boot 3
- Spring Web
- Spring Validation
- Lombok
- Springdoc OpenAPI 2 (Swagger UI)
- Maven


---

## Instrucciones de configuración

### 1. Clonar el repositorio
```bash
git clone https://github.com/brenguardines/gestor-tareas.git
cd gestor-tareas
```


### 2. Ejecución del proyecto

Desde la terminal o IntelliJ IDEA podés ejecutar:

```bash
mvn spring-boot:run
```

O ejecutar directamente la clase principal
`GestorTareasApplication`.

### 3. Acceder a Swagger UI

Una vez corriendo:

- http://localhost:8080/swagger-ui.html

Documentación JSON: http://localhost:8080/v3/api-docs

## API Endpoints
- POST `/tasks`: Crear una tarea
```json
{
  "title": "Estudiar arquitectura de microservicios",
  "description": "Revisar API Gateway, patrones y servicios.",
  "dueDate": "2026-01-07T13:00:00",
  "priority": "MEDIUM"
}
```

- GET `/tasks`: Obtener todas las tareas
- GET `/tasks/{id}`: Obtener tarea por ID
- PUT `/tasks/{id}`: Actualizar una tarea
```json
{
  "title": "Estudiar para el final de Álgebra",
  "description": "Repasar vectores y planos",
  "completed": true,
  "dueDate": "2025-12-25T10:00:00",
  "priority": "HIGH"
}
```


- DELETE `/tasks/{id}`: Eliminar una tarea

## Estructura general del proyecto

```
📦 gestor-tareas
 ┣ 📂controllers
 ┃ ┗ 📜 TaskController.java
 ┣ 📂services
 ┃ ┗ 📜 TaskService.java
 ┣ 📂repositories
 ┃ ┗ 📜 TaskRepository.java
 ┣ 📂model
 ┃ ┗ 📜 Task.java
 ┣ 📂dto
 ┃ ┣ 📜 CreateTaskRequest.java
 ┃ ┣ 📜 UpdateTaskRequest.java
 ┃ ┗ 📜 TaskResponse.java
 ┣ 📂exceptions
 ┃ ┣ 📜 ResourceNotFoundException.java
 ┃ ┗ 📜 GlobalExceptionHandler.java
 ┣ 📂enums
 ┃ ┗ 📜 Priority.java
 ┗ 📜 GestorTareasApplication.java
 ```




👩‍💻 Desarrollado por [Brenda Guardines](https://www.linkedin.com/in/brenda-guardines)