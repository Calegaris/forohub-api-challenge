# ForoHub Challenge - API REST

## 🚀 Descripción del Proyecto
Este proyecto es la solución al desafío "ForoHub" de Alura Latam, una API REST que simula un foro de discusión. La API permite a los usuarios registrarse, publicar tópicos, responder a ellos y gestionar su contenido.

---

## ✨ Funcionalidades (Endpoints)

La API cuenta con los siguientes endpoints para la gestión de tópicos, siguiendo un enfoque CRUD:

### Tópicos

* **POST /topicos**
    - **Descripción**: Registra un nuevo tópico en el foro.
    - **Cuerpo de la solicitud**: `{ "titulo": "...", "mensaje": "...", "autorId": 1, "cursoId": 1 }`

* **GET /topicos**
    - **Descripción**: Lista todos los tópicos del foro, con paginación y ordenamiento por fecha de creación.
    - **Parámetros**: `?page=0&size=10&sort=fechaCreacion,asc`

* **GET /topicos/{id}**
    - **Descripción**: Muestra los detalles de un tópico específico por su ID.
    - **Ejemplo**: `/topicos/1`

* **PUT /topicos**
    - **Descripción**: Actualiza un tópico existente.
    - **Cuerpo de la solicitud**: `{ "id": 1, "titulo": "...", "mensaje": "..." }`

* **DELETE /topicos/{id}**
    - **Descripción**: Elimina un tópico por su ID.
    - **Ejemplo**: `/topicos/1`
    - 
- ### Autenticación (JWT)

* **POST /login**
    - **Descripción**: Autentica a un usuario y genera un token JWT para acceder a los endpoints protegidos.
    - **Cuerpo de la solicitud**: `{ "correo": "...", "contrasena": "..." }`
    - **Respuesta**: Un token JWT en formato de texto plano.

---

## 🛠️ Tecnologías Utilizadas

* **Lenguaje**: Java
* **Framework**: Spring Boot
* **Base de Datos**: PostgreSQL
* **Gestor de Dependencias**: Maven
* **ORM**: JPA / Hibernate
* **Herramienta de Migración**: Hibernate DDL (en lugar de Flyway por compatibilidad)
* **Librerías**: Lombok, Spring Security (temporalmente deshabilitado para desarrollo), Spring Data JPA
* **Documentación de API**: Insomnia
* **Seguridad**: Spring Security
* **Autenticación**: JWT (con la librería Auth0)

---

## 🚀 Cómo Ejecutar el Proyecto

1.  **Clonar el repositorio**: `git clone <URL_del_repositorio>`
2.  **Configurar la base de datos**: Asegúrate de tener PostgreSQL instalado y configurar las credenciales en `src/main/resources/application.properties`.
3.  **Ejecutar la aplicación**: Desde tu IDE o con Maven, ejecuta la clase principal `ForohubApplication`.

---



## ✒️ Autor

* **Luis Angel Calegari**