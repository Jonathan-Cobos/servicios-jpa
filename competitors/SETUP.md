# Configuración Inicial - Competitors App Spring Boot

## Base de Datos

### Opción 1: PostgreSQL (Recomendado)

1. **Instalar PostgreSQL**
   - Descargar de https://www.postgresql.org/download/

2. **Crear base de datos**
   ```sql
   CREATE DATABASE competitors_db;
   ```

3. **Actualizar credenciales en `application.yml`**
   ```yaml
   spring:
     datasource:
       url: jdbc:postgresql://localhost:5432/competitors_db
       username: postgres
       password: tu_contraseña
   ```

### Opción 2: Derby (Desarrollo/Testing)

1. **Ejecutar con perfil Derby**
   ```bash
   mvn spring-boot:run -Dspring.profiles.active=derby
   ```

2. **La base de datos se creará automáticamente en**
   - `jdbc:derby://localhost:1527/competitors_db`

### Opción 3: H2 (En memoria - Muy rápido)

Agregar a `pom.xml`:
```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

Crear `application-h2.yml`:
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
    username: sa
    password: 
  jpa:
    database-platform: org.hibernate.dialect.H2Dialect
    hibernate:
      ddl-auto: create-drop
  h2:
    console:
      enabled: true
```

Ejecutar:
```bash
mvn spring-boot:run -Dspring.profiles.active=h2
```

## Variables de Entorno (Opcional)

```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/competitors_db
export SPRING_DATASOURCE_USERNAME=postgres
export SPRING_DATASOURCE_PASSWORD=contraseña
export SERVER_PORT=8080
```

## Verificar instalación

1. **Iniciar la aplicación**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

2. **Probar endpoint**
   ```bash
   curl -X GET http://localhost:8080/api/competitors
   ```

3. **Resultado esperado (lista vacía)**
   ```json
   []
   ```

## Problemas comunes

### Error: "Cannot connect to database"
- Verificar que la BD está corriendo
- Verificar credenciales en `application.yml`
- Para Derby: `java -jar lib/derbyrun.jar server start`

### Error: "Port 8080 already in use"
- Cambiar puerto en `application.yml`: `server.port: 8090`
- O matar el proceso: `lsof -ti:8080 | xargs kill -9` (Linux/Mac)

### Tabla no se crea automáticamente
- Cambiar `ddl-auto` a `create` en `application.yml`
- Borrar datos con `create-drop` si es necesario

## Testing API con Postman

1. **GET - Listar competidores**
   ```
   GET http://localhost:8080/api/competitors
   ```

2. **POST - Crear competidor**
   ```
   POST http://localhost:8080/api/competitors
   Content-Type: application/json
   
   {
     "name": "Juan",
     "surname": "Pérez",
     "age": 30,
     "telephone": "555-1234",
     "cellphone": "555-5678",
     "address": "Calle 123",
     "city": "Bogotá",
     "country": "Colombia",
     "email": "juan@example.com",
     "password": "pass123"
   }
   ```

3. **POST - Login**
   ```
   POST http://localhost:8080/api/competitors/login
   Content-Type: application/json
   
   {
     "email": "juan@example.com",
     "password": "pass123"
   }
   ```

4. **GET - Obtener por ID**
   ```
   GET http://localhost:8080/api/competitors/1
   ```

5. **PUT - Actualizar**
   ```
   PUT http://localhost:8080/api/competitors/1
   Content-Type: application/json
   
   {
     "name": "Juan Carlos",
     "surname": "Pérez García",
     "age": 31,
     ...
   }
   ```

6. **DELETE - Eliminar**
   ```
   DELETE http://localhost:8080/api/competitors/1
   ```

## Próximas mejoras

- [ ] Agregar validaciones con `@Valid`
- [ ] Implementar JWT para autenticación
- [ ] Agregar Swagger/OpenAPI
- [ ] Crear capas de servicio adicionales
- [ ] Agregar tests unitarios
- [ ] Agregar tests de integración
- [ ] Dockerizar la aplicación
