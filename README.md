## Proyecto Java - Clean Architecture

### Descripción
Este proyecto es una implementación de Clean Architecture en Java con Spring Boot.
El objetivo es demostrar cómo estructurar un sistema aplicando principios de separación de responsabilidades, independencia de frameworks, testabilidad y mantenibilidad.
La aplicación consiste en un servicio RESTful que gestiona libros, permitiendo realizar operaciones CRUD completas sobre una base de datos relacional.

### Arquitectura
El proyecto sigue la Clean Architecture y está organizado en capas:
- Domain
Contiene las entidades centrales del negocio, en este caso Book.
Esta capa es independiente de frameworks y solo refleja las reglas del dominio.
- Application
Define los casos de uso (ICreateBookUseCase, IUpdateBookUseCase, etc.) y su implementación en BookServiceImpl.
Además, maneja excepciones específicas de aplicación.
- Infrastructure
Contiene la integración con frameworks y tecnologías externas:
  - Controller: Exposición de endpoints REST (BookController).
  - Persistence: Entidad persistente (BookEntity), repositorios (BookRepositoryImpl, IJpaBookRepository) y mapeadores (BookMapper).
  - Exception handling: GlobalExceptionHandler para gestión centralizada de errores.
- Shared
Incluye elementos reutilizables como DTOs (BookRequestDto, BookResponseDto), utilidades (PatcherUtil, ValidatorUtil) y mappers (BookDtoMapper).

### Características principales
- Implementación de CRUD completo para libros.
- Separación de capas siguiendo Clean Architecture.
- Manejo centralizado de excepciones con GlobalExceptionHandler.
- DTOs y mappers para garantizar independencia entre dominio y transporte de datos.
- Validaciones y utilidades de soporte.
- Pruebas unitarias y de integración para servicios, controladores y utilidades.

### Tecnologías utilizadas
- Java 21
- Spring Boot 3
- Spring Data JPA
- MySQL
- JUnit 5 & Mockito
- Maven

### Configuración del proyecto
- El proyecto utiliza variables de entorno para la configuración de la base de datos.

### Ejecución
1. Clonar el repositorio.
2. Configurar las variables de entorno de MySQL (DB_HOST_MYSQL, DB_PORT_MYSQL, DB_NAME_MYSQL, DB_USERNAME_MYSQL, DB_PASSWORD_MYSQL).
3. Ejecutar:
  - mvn clean install
  - mvn spring-boot:run
4. La API estará disponible en: http://localhost:8080

### Endpoints principales
- POST /api/books
- GET /api/books 
- GET /api/books/{id}
- PATCH /api/books/{id}
- PUT /api/books/{id}
- DELETE /api/books/{id}

### Pruebas
El proyecto incluye cobertura de pruebas en distintas capas:
- Servicios: BookServiceImplTest
- Controladores: BookControllerTest
- Utilidades: PatcherUtilTest, ValidatorUtilTest
- Integración general: SolidApplicationTests

### Principios aplicados
- Clean Architecture
- Principios SOLID
- Independencia de frameworks
- Inversión de dependencias
- Separación entre dominio y transporte de datos
