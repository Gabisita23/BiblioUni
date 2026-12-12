# 📚 BiblioUni — Sistema de Gestión de Biblioteca Universitaria

BiblioUni es un sistema web para la gestión de una biblioteca universitaria. Permite administrar libros, autores, categorías, usuarios y préstamos, además de consultar reseñas y realizar búsquedas mediante APIs externas.

El sistema cuenta con un backend desarrollado con Spring Boot y una interfaz web desarrollada con HTML, CSS y JavaScript.

---

## 🎯 Objetivo

Desarrollar una solución segura y funcional para gestionar los principales procesos de una biblioteca universitaria, permitiendo:

- Registrar y consultar libros.
- Gestionar autores y categorías.
- Registrar usuarios y roles.
- Registrar préstamos y devoluciones.
- Consultar el historial de préstamos.
- Gestionar reseñas de libros.
- Proteger el acceso mediante autenticación JWT.
- Integrar APIs externas relacionadas con información bibliográfica y académica.

---

## 🛠️ Tecnologías utilizadas

### Backend
- Java
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- Spring Security
- JWT
- Maven
- RestClient

### Bases de datos
- MySQL
- MongoDB

### Frontend
- HTML5
- CSS3
- JavaScript

### Documentación y pruebas
- Swagger / OpenAPI
- Postman
- GitHub

---

## 🏗️ Arquitectura

El sistema utiliza una arquitectura por capas:

```text
Frontend
   │
   ▼
Controllers
   │
   ▼
Services
   │
   ▼
Repositories
   │
   ├──────────────► MySQL
   │
   └──────────────► MongoDB
   │
   └──────────────► APIs externas
```

El backend centraliza la lógica del sistema y permite la comunicación entre la interfaz, las bases de datos y los servicios externos.

---

## 🗄️ Bases de datos

### MySQL

MySQL almacena la información principal del sistema:

- Libros
- Autores
- Categorías
- Usuarios
- Roles
- Préstamos

Base de datos utilizada:

```text
negocio_db
```

Puerto utilizado durante el desarrollo:

```text
3307
```

### MongoDB

MongoDB se utiliza para almacenar las reseñas de los libros.

Base de datos:

```text
biblioteca_mongo
```

Colección:

```text
resenas
```

Puerto utilizado durante el desarrollo:

```text
27017
```

---

## 🔐 Seguridad

BiblioUni utiliza autenticación mediante **JWT (JSON Web Token)**.

El usuario debe iniciar sesión para acceder a los endpoints protegidos.

### Roles

#### ADMIN

Puede:

- Consultar libros.
- Registrar libros.
- Registrar préstamos.
- Registrar devoluciones.
- Gestionar usuarios.

#### USUARIO

Puede:

- Iniciar sesión.
- Consultar el catálogo.
- Consultar sus préstamos.
- Consultar reseñas.

Las operaciones protegidas requieren autenticación mediante un token JWT.

---

## 📖 Principales funcionalidades

### Catálogo

Permite:

- Listar libros.
- Buscar libros.
- Registrar nuevos libros.
- Consultar autores.
- Consultar categorías.
- Consultar libros disponibles.

### Préstamos

Permite:

- Registrar préstamos.
- Consultar préstamos.
- Consultar préstamos por ID.
- Registrar devoluciones.
- Consultar el historial.

### Usuarios

Permite consultar y gestionar los usuarios según los permisos correspondientes.

### Reseñas

Las reseñas se almacenan en MongoDB y permiten registrar:

- Libro.
- Usuario.
- Comentario.
- Calificación.

---

## 🌐 APIs externas

El proyecto integra tres APIs externas de manera síncrona.

### 1. Open Library

Se utiliza para realizar búsquedas de libros y obtener información bibliográfica.

Endpoint interno:

```text
GET /api/external/openlibrary/buscar?titulo={titulo}
```

### 2. Gutendex

Se utiliza para consultar libros disponibles en el catálogo de dominio público.

Endpoint interno:

```text
GET /api/external/gutendex/buscar?titulo={titulo}
```

### 3. OpenAlex

Se utiliza para realizar búsquedas de trabajos académicos.

Endpoint interno:

```text
GET /api/external/openalex/buscar?titulo={titulo}
```

Las tres integraciones fueron implementadas mediante `RestClient` de Spring y probadas desde Swagger.

---

## ✅ Validaciones y manejo de errores

El sistema cuenta con validaciones mediante Jakarta Validation.

Por ejemplo, en los libros:

- El título es obligatorio.
- El stock no puede ser negativo.
- El stock es obligatorio.

Además, se implementó un manejo centralizado de errores mediante:

```text
GlobalExceptionHandler
```

Las solicitudes con datos inválidos devuelven una respuesta HTTP `400 Bad Request`.

---

## 📑 Documentación de la API

La API puede ser consultada mediante Swagger.

Con el proyecto ejecutándose, ingresar a:

```text
http://localhost:8080/swagger-ui/index.html
```

Desde Swagger se pueden consultar y probar los endpoints disponibles.

---

## 🚀 Requisitos

Antes de ejecutar el proyecto se necesita tener instalado:

- Java
- Maven
- MySQL
- MongoDB
- Git

---

## ⚙️ Configuración

### 1. Clonar el repositorio

```bash
git clone URL_DEL_REPOSITORIO
```

Ingresar a la carpeta:

```bash
cd NOMBRE_DEL_PROYECTO
```

### 2. Configurar MySQL

Crear la base de datos:

```sql
CREATE DATABASE negocio_db;
```

Configurar las credenciales de MySQL en el archivo de configuración del proyecto.

El proyecto utiliza el puerto:

```text
3307
```

### 3. Configurar MongoDB

Asegurarse de que MongoDB esté ejecutándose en:

```text
mongodb://localhost:27017
```

La aplicación utiliza la base de datos:

```text
biblioteca_mongo
```

### 4. Ejecutar el proyecto

Desde la carpeta del backend:

```bash
mvn spring-boot:run
```

También puede ejecutarse desde el IDE utilizado para el proyecto.

---

## 🔑 Inicio de sesión

El sistema cuenta con autenticación mediante JWT.

El endpoint de inicio de sesión es:

```text
POST /api/auth/login
```

Después de iniciar sesión, el token JWT debe utilizarse para acceder a los endpoints protegidos.

---

## 🧪 Pruebas

Durante el desarrollo se realizaron pruebas mediante:

- Swagger.
- Postman.
- Pruebas de autenticación.
- Pruebas de autorización por roles.
- Pruebas CRUD.
- Pruebas de préstamos y devoluciones.
- Pruebas de validaciones.
- Pruebas de integración con las tres APIs externas.

---

## 📂 Estructura principal del proyecto

```text
src/
└── main/
    ├── java/
    │   └── com.pruebafinaldenegocios.backend/
    │       ├── config/
    │       ├── controller/
    │       ├── entity/
    │       ├── exception/
    │       ├── repository/
    │       ├── security/
    │       └── service/
    │
    └── resources/
        └── application.properties
```

---

## 📌 Información del proyecto

**Proyecto:** BiblioUni  
**Tipo:** Sistema de gestión de biblioteca universitaria  
**Backend:** Spring Boot  
**Bases de datos:** MySQL y MongoDB  
**Autenticación:** JWT  
**Documentación:** Swagger / OpenAPI  
**Pruebas:** Postman y Swagger

---

## 👥 Integrantes

- Jeanpiere Carmin
- Mayte Rodriguez
- María Linares

---

## 📄 Documentación técnica

El proyecto cuenta con un informe técnico que contiene:

- Descripción del sistema.
- Problemática.
- Objetivos.
- Arquitectura.
- Diagrama de entidades.
- Diagrama de clases.
- Diagrama de casos de uso.
- Diagrama de secuencia.
- Seguridad.
- Persistencia.
- APIs externas.
- Evidencias de pruebas.
- Conclusiones.

---

## 📜 Licencia

Proyecto académico desarrollado con fines educativos.