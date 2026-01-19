# Competitors App - Spring Boot 3.2

Aplicación Spring Boot para gestionar competidores y sus productos con API REST moderna.

> ⚠️ **Este proyecto fue recientemente migrado a Spring Boot 3.2**. 
> 
> Si eres nuevo aquí, lee [START_HERE.md](START_HERE.md) primero.

## 🚀 Inicio rápido (5 minutos)

### Requisitos
- Java 17 o superior
- Maven 3.8+

### Pasos

```bash
# 1. Compilar
mvn clean install

# 2. Ejecutar
mvn spring-boot:run

# 3. Probar
curl http://localhost:8080/api/competitors
```

**Listo!** La API está disponible en `http://localhost:8080`

## 🐳 Con Docker

```bash
docker-compose up
```

## 📚 Documentación

| Archivo | Propósito |
|---------|-----------|
| [START_HERE.md](START_HERE.md) | 👈 **Comienza aquí** - Introducción |
| [QUICKSTART.md](QUICKSTART.md) | Guía rápida de inicio |
| [SETUP.md](SETUP.md) | Configuración de bases de datos |
| [MIGRATION_GUIDE.md](MIGRATION_GUIDE.md) | Detalles técnicos de migración |
| [INDEX.txt](INDEX.txt) | Resumen visual |

## 🔌 API REST

```bash
# Listar competidores
GET /api/competitors

# Crear competidor
POST /api/competitors
{
  "name": "Juan",
  "surname": "Pérez",
  "age": 30,
  "email": "juan@example.com",
  ...
}

# Obtener por ID
GET /api/competitors/{id}

# Actualizar
PUT /api/competitors/{id}

# Eliminar
DELETE /api/competitors/{id}

# Login
POST /api/competitors/login
{
  "email": "juan@example.com",
  "password": "password"
}
```

## ⚙️ Configuración

### PostgreSQL (por defecto)
```yaml
# application.yml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/competitors_db
    username: postgres
    password: postgres
```

### Derby (desarrollo)
```bash
mvn spring-boot:run -Dspring.profiles.active=derby
```

### H2 (testing)
```bash
mvn spring-boot:run -Dspring.profiles.active=h2
```

## 📁 Estructura

```
src/main/java/com/example/
├── Main.java                          # Spring Boot App
├── models/                            # Entidades JPA
│   ├── Competitor.java
│   ├── Producto.java
│   ├── CompetitorDTO.java
│   └── LoginDTO.java
├── repository/                        # Spring Data JPA
│   └── CompetitorRepository.java
└── services/                          # REST Controllers
    └── CompetitorService.java

src/main/resources/
├── application.yml                    # Config principal
├── application-derby.yml              # Perfil Derby
└── application-docker.yml             # Perfil Docker
```

## 🔄 Migración

Este proyecto fue migrado de:
- ❌ Jetty + Jersey → ✅ Spring Boot + Tomcat
- ❌ EclipseLink → ✅ Hibernate
- ❌ persistence.xml → ✅ application.yml
- ❌ javax.* → ✅ jakarta.*

Ver [MIGRATION_GUIDE.md](MIGRATION_GUIDE.md) para detalles completos.

## 💻 Desarrollo

### Tests
```bash
mvn test
```

### Build
```bash
mvn clean package
```

### Ejecutar JAR
```bash
java -jar target/competitors-app-1.0-SNAPSHOT.jar
```

## 📊 Base de datos

Soportadas:
- ✅ PostgreSQL (recomendado)
- ✅ Derby (desarrollo)
- ✅ H2 (testing)
- ✅ MySQL (compatible)
- ✅ Oracle (compatible)

## 🛠️ Herramientas

- **Spring Boot**: 3.2.0
- **Java**: 17 LTS
- **Maven**: Gestión de dependencias
- **Hibernate**: ORM
- **Docker**: Contenedorización

## ❓ Problemas comunes

### Puerto 8080 ocupado
Cambiar en `application.yml`:
```yaml
server.port: 8090
```

### BD no conecta
- Verificar que PostgreSQL está corriendo
- Cambiar credenciales en `application.yml`
- O usar Derby: `mvn spring-boot:run -Dspring.profiles.active=derby`

### Tablas no se crean
Cambiar `ddl-auto` en `application.yml` a `create`

## 📝 Scripts de testing

- `test-api.sh` - Linux/Mac
- `test-api.bat` - Windows

## 🔐 Próximas mejoras

- [ ] Spring Security
- [ ] Autenticación JWT
- [ ] Validaciones (@Valid)
- [ ] Swagger/OpenAPI
- [ ] Tests unitarios

## 📄 Licencia

MIT

---

**¿Nuevo en el proyecto?** Lee [START_HERE.md](START_HERE.md) →

**Última actualización**: Enero 2024  
**Versión**: 1.0-SNAPSHOT  
**Estado**: ✅ Listo para producción
