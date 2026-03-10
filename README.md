# ForoHub - Challenge Alura Backend

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.3-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)
![JWT](https://img.shields.io/badge/JWT-Auth0-black)

## Descripción del Proyecto
**ForoHub** es una API REST robusta desarrollada en Java con el framework Spring Boot. Este proyecto simula el funcionamiento del backend de un foro de discusión, permitiendo a los usuarios gestionar tópicos (preguntas), publicar respuestas y autenticarse de manera segura mediante tokens JWT.

El desafío consistió en replicar a nivel de backend el funcionamiento de un foro real, aplicando las mejores prácticas de desarrollo, validación de datos y seguridad informática.

## 🚀 Funcionalidades Principales

### Gestión de Tópicos
- **Registro:** Creación de nuevos hilos de discusión con validación de duplicados (Título y Mensaje).
- **Listado:** Visualización paginada y ordenada de los tópicos activos.
- **Detalle:** Consulta exhaustiva de un tópico específico, incluyendo sus metadatos y **todas las respuestas asociadas**.
- **Edición:** Actualización controlada de la información de un tópico.
- **Eliminación:** Borrado físico de registros directamente desde la base de datos.

### Seguridad y Control de Acceso
- **Autenticación:** Sistema de Login que genera un Token JWT (JSON Web Token) válido por 2 horas.
- **Protección de Rutas:** Solo los usuarios autenticados pueden interactuar con los recursos de la API.
- **Stateless:** Implementación de seguridad sin estado para una arquitectura moderna y escalable.

### Extensiones del Desafío (Power-Ups)
- **Gestión de Respuestas:** Implementación completa del endpoint `/respuestas` para fomentar la interacción.
- **Base de Datos Dinámica:** Uso de **Flyway** para migraciones automáticas y versionadas del esquema SQL.

## 🛠️ Tecnologías y Herramientas
- **Lenguaje:** Java 17.
- **Framework:** Spring Boot 3.
- **Persistencia:** Spring Data JPA & Hibernate.
- **Base de Datos:** MySQL / MariaDB.
- **Seguridad:** Spring Security & Auth0 JWT.
- **Gestión de Dependencias:** Maven.
- **Versionado de DB:** Flyway Migration.
- **Utilidades:** Lombok & Jakarta Validation.

## ⚙️ Instalación y Configuración
1. Clone este repositorio: `git clone https://github.com/adrencina/forohub-proyecto-alura.git`
2. Configure sus credenciales de base de datos en `src/main/resources/application.properties`.
3. Asegúrese de tener instalado el JDK 17 y Maven.
4. Ejecute el proyecto: `./mvnw spring-boot:run`
5. Acceda a la API en `http://localhost:8080`.

## 🛡️ Credenciales de Prueba
Para realizar pruebas iniciales, el sistema ya cuenta con un usuario pre-cargado a través de las migraciones de Flyway:

- **Usuario:** `admin`
- **Contraseña:** `123456`

Utilice el endpoint `POST /login` con estas credenciales para obtener su Token JWT y autorizar las solicitudes a los demás endpoints.

---
## Autor
**Encina Adrián**  
*Desarrollador de Software*  
[LinkedIn](https://www.linkedin.com/in/adrian-encina-android/) | [GitHub](https://github.com/adrencina)
