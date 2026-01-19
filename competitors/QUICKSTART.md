# Quick Start - Competitors App

## 🚀 Inicio rápido

### 1️⃣ Compilar e instalar dependencias
```bash
mvn clean install
```

### 2️⃣ Ejecutar la aplicación
```bash
mvn spring-boot:run
```

### 3️⃣ Verificar que está corriendo
```bash
curl -X GET http://localhost:8080/api/competitors
```

**Resultado esperado:**
```json
[]
```

---

## 🐳 Con Docker (recomendado)

```bash
# Construir y ejecutar con Docker Compose
docker-compose up

# O solamente:
docker-compose up -d
```

La aplicación estará en `http://localhost:8080`

---

## 📝 Ejemplos de API

### Crear un competidor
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

### Listar competidores
```bash
curl -X GET http://localhost:8080/api/competitors
```

### Login
```bash
curl -X POST http://localhost:8080/api/competitors/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "juan@example.com",
    "password": "pass123"
  }'
```

---

## 📚 Documentación

- [MIGRATION_GUIDE.md](MIGRATION_GUIDE.md) - Guía de migración completa
- [SETUP.md](SETUP.md) - Configuración de bases de datos
- [MIGRATION_SUMMARY.md](MIGRATION_SUMMARY.md) - Resumen de cambios

---

## ⚙️ Configuración de BD

### PostgreSQL (recomendado)
```yaml
# application.yml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/competitors_db
    username: postgres
    password: postgres
```

### Derby
```bash
mvn spring-boot:run -Dspring.profiles.active=derby
```

### H2 (en memoria)
```bash
mvn spring-boot:run -Dspring.profiles.active=h2
```

---

## 🔍 Troubleshooting

### Puerto 8080 ocupado
```bash
# Linux/Mac: cambiar puerto
mvn spring-boot:run -Dserver.port=8090

# Windows: cambiar en application.yml
server:
  port: 8090
```

### BD no conecta
- Verificar que PostgreSQL está corriendo
- Verificar credenciales en `application.yml`
- Usar Derby si no tengo PostgreSQL disponible

### Tablas no se crean
- Cambiar en `application.yml`: `ddl-auto: create` (en lugar de `update`)

---

## 📊 Estructura del proyecto

```
competitors-app/
├── pom.xml                          # Dependencias Maven
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── Main.java            # Spring Boot App
│   │   │   ├── models/              # Entidades JPA
│   │   │   ├── repository/          # Spring Data JPA
│   │   │   └── services/            # REST Controllers
│   │   └── resources/
│   │       └── application.yml      # Configuración
│   └── test/                        # Tests
├── Dockerfile                       # Contenedor
├── docker-compose.yml               # Orquestación
└── *.md                            # Documentación
```

---

## 🎯 Próximas mejoras

- [ ] Agregar autenticación JWT
- [ ] Agregar validaciones
- [ ] Agregar tests
- [ ] Agregar Swagger/OpenAPI
- [ ] Dockerizar completamente

---

**Estado**: ✅ Listo para desarrollo

Para más información, revisar [MIGRATION_GUIDE.md](MIGRATION_GUIDE.md)
