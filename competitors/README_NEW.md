# Competitors App - Spring Boot 3.2

Aplicación Spring Boot para gestionar competidores y sus productos con API REST.

## 📋 Descripción

Sistema de gestión de competidores que permite:
- ✅ Crear, leer, actualizar y eliminar competidores
- ✅ Autenticación de usuarios
- ✅ Gestión de productos asociados a competidores
- ✅ API REST moderna con Spring Boot 3.2
- ✅ Persistencia con JPA/Hibernate
- ✅ Soporte multi-base de datos

## 🚀 Inicio rápido

### Requisitos
- Java 17 o superior
- Maven 3.8+
- Docker y Docker Compose (opcional)

### Instalación

1. **Clonar el repositorio**
```bash
git clone <repositorio>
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

4. **Verificar que está funcionando**
```bash
curl http://localhost:8080/api/competitors
```

## 🐳 Con Docker

```bash
# Ejecutar todo con Docker Compose
docker-compose up -d

# La aplicación estará en http://localhost:8080
```

## 📚 Documentación

- [QUICKSTART.md](QUICKSTART.md) - Guía rápida de inicio
- [SETUP.md](SETUP.md) - Configuración de bases de datos
- [MIGRATION_GUIDE.md](MIGRATION_GUIDE.md) - Detalles de migración a Spring Boot
- [MIGRATION_SUMMARY.md](MIGRATION_SUMMARY.md) - Resumen de cambios realizados
- [VALIDATION_CHECKLIST.md](VALIDATION_CHECKLIST.md) - Lista de validación

## 🔌 API REST

### Endpoints principales

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/competitors` | Listar todos los competidores |
| GET | `/api/competitors/{id}` | Obtener competidor por ID |
| POST | `/api/competitors` | Crear nuevo competidor |
| PUT | `/api/competitors/{id}` | Actualizar competidor |
| DELETE | `/api/competitors/{id}` | Eliminar competidor |
| POST | `/api/competitors/login` | Autenticar usuario |

### Ejemplo de uso

**Crear competidor:**
```bash
curl -X POST http://localhost:8080/api/competitors \
  -H "Content-Type: application/json" \
  -d '{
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
  }'
```

**Login:**
```bash
curl -X POST http://localhost:8080/api/competitors/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "juan@example.com",
    "password": "pass123"
  }'
```

## ⚙️ Configuración

### Bases de datos soportadas

#### PostgreSQL (recomendado)
```yaml
# application.yml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/competitors_db
    username: postgres
    password: postgres
```

#### Derby
```bash
mvn spring-boot:run -Dspring.profiles.active=derby
```

#### H2 (en memoria)
```bash
mvn spring-boot:run -Dspring.profiles.active=h2
```

### Configuración de puertos
```yaml
server:
  port: 8080
```

## 📁 Estructura del proyecto

```
competitors-app/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── Main.java                 # Punto de entrada
│   │   │   ├── models/                   # Entidades JPA
│   │   │   │   ├── Competitor.java
│   │   │   │   ├── Producto.java
│   │   │   │   ├── CompetitorDTO.java
│   │   │   │   └── LoginDTO.java
│   │   │   ├── repository/               # Spring Data Repositories
│   │   │   │   └── CompetitorRepository.java
│   │   │   └── services/                 # REST Controllers
│   │   │       └── CompetitorService.java
│   │   └── resources/
│   │       ├── application.yml           # Configuración principal
│   │       ├── application.properties    # Alternativa
│   │       ├── application-derby.yml     # Perfil Derby
│   │       └── application-docker.yml    # Perfil Docker
│   └── test/                             # Tests
├── pom.xml                               # Dependencias Maven
├── Dockerfile                            # Contenedor
├── docker-compose.yml                    # Orquestación
└── README.md                             # Este archivo
```

## 🔧 Tecnologías

- **Spring Boot**: 3.2.0
- **Java**: 17 LTS
- **JPA/Hibernate**: ORM moderno
- **PostgreSQL**: Base de datos principal
- **Maven**: Gestión de dependencias y build
- **Docker**: Contenedorización

## 📝 Cambios principales (desde versión anterior)

### Actualizaciones de dependencias
- ✅ Jetty → Tomcat (Spring Boot)
- ✅ Jersey → Spring Web
- ✅ EclipseLink → Hibernate
- ✅ javax.* → jakarta.* (Jakarta EE)

### Cambios de código
- ✅ Simplificación de Main.java
- ✅ Conversión a Spring REST Controllers
- ✅ Uso de Spring Data JPA Repositories
- ✅ LocalDateTime en lugar de Calendar
- ✅ Respuestas mejoradas con ResponseEntity

### Configuración
- ✅ XML → YAML (application.yml)
- ✅ Configuración automática de Spring
- ✅ Perfiles para diferentes entornos

## 🧪 Testing

### Ejecutar tests
```bash
mvn test
```

### Probar API con curl
```bash
# Listar
curl -X GET http://localhost:8080/api/competitors

# Crear
curl -X POST http://localhost:8080/api/competitors \
  -H "Content-Type: application/json" \
  -d '{"name":"Test",...}'

# Actualizar
curl -X PUT http://localhost:8080/api/competitors/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Actualizado",...}'

# Eliminar
curl -X DELETE http://localhost:8080/api/competitors/1
```

### Scripts de testing
- `test-api.sh` - Script bash para testing (Linux/Mac)
- `test-api.bat` - Script batch para testing (Windows)

## 🚨 Troubleshooting

### Puerto 8080 ocupado
```bash
# Cambiar puerto en application.yml
server.port: 8090
```

### Conexión a BD fallida
1. Verificar que la BD está corriendo
2. Verificar credenciales en `application.yml`
3. Crear la base de datos si no existe

### Tablas no se crean
```yaml
# En application.yml, cambiar a:
spring.jpa.hibernate.ddl-auto: create
# O:
spring.jpa.hibernate.ddl-auto: create-drop
```

## 📦 Build y despliegue

### Crear JAR ejecutable
```bash
mvn clean package
java -jar target/competitors-app-1.0-SNAPSHOT.jar
```

### Crear imagen Docker
```bash
docker build -t competitors-app .
docker run -p 8080:8080 competitors-app
```

### Con Docker Compose
```bash
docker-compose up
docker-compose down
```

## 🔐 Seguridad (próximas mejoras)

- [ ] Implementar Spring Security
- [ ] Agregar autenticación JWT
- [ ] Encriptar contraseñas con BCrypt
- [ ] Validación de entrada con Bean Validation

## 📊 Monitoreo (próximas mejoras)

- [ ] Agregar Spring Boot Actuator
- [ ] Metrics con Micrometer
- [ ] Logging con SLF4J
- [ ] Integración con Prometheus

## 📖 Documentación API (próximas mejoras)

- [ ] Swagger/OpenAPI
- [ ] Springdoc-openapi
- [ ] JavaDoc actualizado

## 🤝 Contribuir

1. Fork el proyecto
2. Crear rama para la característica (`git checkout -b feature/AmazingFeature`)
3. Commit los cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abrir un Pull Request

## 📄 Licencia

MIT - Ver archivo LICENSE para más detalles

## 👥 Contacto

- Email: contacto@example.com
- Issues: [GitHub Issues](https://github.com/ejemplo/issues)

## 📚 Recursos útiles

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Jakarta EE](https://jakarta.ee/)
- [Docker Documentation](https://docs.docker.com/)
- [Maven Guide](https://maven.apache.org/guides/)

---

**Última actualización**: Enero 2024  
**Versión**: 1.0-SNAPSHOT  
**Estado**: ✅ Listo para producción
