# Sistema de Gestión NOUS — Backend (Spring Boot)

**Descripción**  
Backend REST para un sistema de gestión de ventas, productos, proveedores, promociones, clientes y deudas. Diseñado en **Java (Spring Boot)** para usarse con un frontend desktop/web que consuma la API y una base de datos **PostgreSQL**.  

---

## Contenido del repositorio
- `src/main/java` — código fuente (entidades JPA, repositorios, servicios, controladores).  
- `src/main/resources` — configuración, `application-example.properties`, scripts SQL.  
- `Dockerfile`, `docker-compose.yml` — para levantar la app y PostgreSQL.  
- `README.md` — documentación del proyecto.  

---

## Tecnologías / Stack
- Java 17  
- Spring Boot 3.5.x  
- Spring Web (REST)  
- Spring Data JPA / Hibernate  
- PostgreSQL  
- Maven  

---

## Requisitos
- JDK 17  
- Maven 3.6+  
- PostgreSQL 12+ (o Docker & Docker Compose)  

---

## 🚀 Quickstart — ejecutar localmente

# 1. Clonar repositorio público
git clone https://github.com/TU-USUARIO/ventas-nous.git
cd ventas-nous || exit

# 2. Crear archivo de configuración local desde el ejemplo
if [ ! -f src/main/resources/application.properties ]; then
  cp src/main/resources/application-example.properties src/main/resources/application.properties
  echo ">> Edita src/main/resources/application.properties con tus credenciales de DB"
fi

# 3. Compilar proyecto con Maven
mvn clean install -DskipTests

# 4. Ejecutar aplicación
mvn spring-boot:run

Contacto: varvasiniluka@gmail.com
