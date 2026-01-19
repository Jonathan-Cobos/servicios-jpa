# Competitors Application - Spring Boot

Esta es una aplicación Spring Boot que gestiona competidores y sus productos.

## Cambios realizados en la migración a Spring Boot

### Dependencias actualizadas
- ✅ Se reemplazó Jetty por Tomcat (incluido en Spring Boot)
- ✅ Se reemplazó Jersey por Spring Web MVC
- ✅ Se reemplazó EclipseLink por Hibernate (JPA)
- ✅ Se actualizó EJB/PersistenceContext por Spring Data JPA
- ✅ Se migró a Jakarta EE (javax.* → jakarta.*)
- ✅ Se actualizó pom.xml a usar Spring Boot parent

### Cambios en el código

#### 1. **Main.java**
   - Se simplificó a una clase Spring Boot standard
   - Se reemplazó configuración manual de Jetty por `@SpringBootApplication`
   - Se usa `SpringApplication.run()`

#### 2. **Modelos (Competitor.java, Producto.java)**
   - Se actualizaron imports de `javax.persistence.*` a `jakarta.persistence.*`
   - Se reemplazó `Calendar` por `LocalDateTime` (más moderno)
   - Se mejoró la gestión de timestamps con `@PrePersist` y `@PreUpdate`

#### 3. **Servicios (CompetitorService.java)**
   - Se convirtió de JAX-RS `@Path` a Spring `@RestController`
   - Se reemplazó `@PersistenceContext` y `EntityManager` por `CompetitorRepository`
   - Endpoints mejorados con `ResponseEntity` para manejo de errores
   - Se agregó `@CrossOrigin` para CORS
   - Se agregó `@PostMapping`, `@GetMapping`, `@PutMapping`, `@DeleteMapping`

#### 4. **Repositorio (CompetitorRepository.java) - NUEVO**
   - Se creó interfaz `JpaRepository` para acceso a datos
   - Se agregaron métodos custom: `findByEmail()`, `findByEmailAndPassword()`

#### 5. **Configuración**
   - Se eliminó `persistence.xml`
   - Se creó `application.yml` con configuración de bases de datos
   - Se creó `application-derby.yml` como perfil alternativo
   - Soporta PostgreSQL y Derby

## Ejecución

### Requisitos
- Java 17+
- Maven 3.8+

### Pasos para ejecutar

1. **Clonar/acceder al proyecto**
```bash
cd competitors-master
```

2. **Compilar el proyecto**
```bash
mvn clean install
```

3. **Ejecutar la aplicación**
```bash
mvn spring-boot:run
```

O como JAR:
```bash
mvn package
java -jar target/competitors-app-1.0-SNAPSHOT.jar
```

4. **Acceder a la aplicación**
   - URL base: `http://localhost:8080`
   - API base: `http://localhost:8080/api/competitors`

## Endpoints API

### Competidores

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/competitors` | Obtener todos los competidores |
| GET | `/api/competitors/{id}` | Obtener un competidor por ID |
| POST | `/api/competitors` | Crear un nuevo competidor |
| PUT | `/api/competitors/{id}` | Actualizar un competidor |
| DELETE | `/api/competitors/{id}` | Eliminar un competidor |
| POST | `/api/competitors/login` | Autenticarse |

### Ejemplos

**Crear competidor:**
```json
POST /api/competitors
Content-Type: application/json

{
  "name": "Juan",
  "surname": "Pérez",
  "age": 25,
  "telephone": "1234567890",
  "cellphone": "9876543210",
  "address": "Calle 123",
  "city": "Bogotá",
  "country": "Colombia",
  "email": "juan@example.com",
  "password": "password123"
}
```

**Login:**
```json
POST /api/competitors/login
Content-Type: application/json

{
  "email": "juan@example.com",
  "password": "password123"
}
```

## Configuración de Base de Datos

### PostgreSQL (por defecto)
Editar `application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/competitors_db
    username: postgres
    password: postgres
```

### Derby
Ejecutar con perfil Derby:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=derby"
```

## Estructura de directorios

```
src/main/java/com/example/
├── Main.java                          # Entrada de la aplicación
├── models/
│   ├── Competitor.java                # Entidad JPA
│   ├── Producto.java                  # Entidad JPA
│   ├── CompetitorDTO.java             # DTO para requests
│   └── LoginDTO.java                  # DTO para login
├── repository/
│   └── CompetitorRepository.java      # Spring Data JPA Repository
└── services/
    └── CompetitorService.java         # REST Controller

src/main/resources/
├── application.yml                    # Configuración principal
└── application-derby.yml              # Perfil para Derby
```

## Próximos pasos (opcional)

Para mejorar aún más la aplicación:

1. **Agregar validaciones**
   ```java
   @Valid @RequestBody CompetitorDTO
   ```

2. **Agregar autenticación JWT**
   - Spring Security + JWT para tokens

3. **Agregar swagger/OpenAPI**
   ```xml
   <dependency>
       <groupId>org.springdoc</groupId>
       <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
       <version>2.0.0</version>
   </dependency>
   ```

4. **Agregar capas de servicios**
   - Crear `CompetitorApplicationService` separado del controller

5. **Agregar excepciones custom**
   - `@ControllerAdvice` para manejo de excepciones

6. **Agregar logging**
   - Usar `@Slf4j` de Lombok

## Archivos eliminados/descontinuados

- ❌ `PersistenceManager.java` - No necesario con Spring Boot
- ❌ `web.xml` - Spring Boot usa configuración automática
- ❌ `persistence.xml` - Reemplazado por `application.yml`
- ❌ Dependencias Jetty/Jersey/EclipseLink - Reemplazadas

## Licencia

MIT
