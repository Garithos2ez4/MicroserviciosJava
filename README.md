API de Información de Cliente y Productos
 Financieros
 🚀 Descripción General
 Este proyecto implementa un sistema basado en microservicios que permite consultar la información
 de un cliente y sus productos financieros (cuentas de ahorro, tarjetas de crédito, etc.) a partir de un
 codigoUnico encriptado.
 El sistema está compuesto por:
 • 
• 
• 
Microservicio 
cliente-service : maneja la información del cliente.
 Microservicio 
producto-service : maneja la información de los productos financieros.
 BFF 
bff-service : orquesta las respuestas y expone la API final.
 🔧 Tecnologías y herramientas
 • 
• 
• 
• 
• 
• 
• 
• 
• 
• 
Java 17 (uso de Streams, Lambdas, Optionals, Predicate, etc.)
 Spring Boot, Spring Security, Spring Data JPA, Spring WebFlux
 OAuth 2.0 para autenticación
 Docker y Docker Compose
 MySQL 8 como base de datos
 Lombok, MapStruct, Gson/Jackson
 JUnit 5 para pruebas
 Logback para logging
 AOP (Aspect-Oriented Programming)
 OpenAPI (Swagger) para documentación
 🔒 Autenticación
 La API está protegida mediante OAuth 2.0. Las credenciales para acceder están en el archivo
 application.properties :
 usuario=admin
 password=1234
 📂 Estructura del Proyecto
 .
 ├── cliente-service
 ├── producto-service
 ├── bff-service
 ├── docker-compose.yml
 └── README.md
 1
�
� Flujo de datos
 1. 
2. 
3. 
4. 
5. 
6. 
El usuario hace una petición al endpoint 
codigoUnico encriptado.
 El BFF desencripta el 
/api/bff/{codigoUnico} con autenticación y un 
codigoUnico y hace llamadas internas a:
 cliente-service para obtener datos personales
 producto-service para obtener productos financieros
 El BFF agrega un header 
Tracking-ID y lo propaga a ambos microservicios.
 Se retorna una respuesta unificada al cliente con la información del cliente y sus productos.
 🔍 Uso desde Postman
 1. 
2. 
3. 
4. 
5. 
{
 En Postman, usar:
 URL: 
http://localhost:8083/api/bff/{codigoUnico}
 Header: 
Authorization: Basic {base64(admin:1234)}
 El valor 
{codigoUnico} debe ser encriptado.
 Ejemplo de respuesta:
 "cliente": {
 "nombres": "KENY",
 "apellidos": "RAMOS",
 "tipoDocumento": "DNI",
 "numeroDocumento": "4987321"
 },
 "productos": [
 {
 "tipo": "CUENTA SIMPLE",
 "nombre": "Cuenta Ahorro",
 "saldo": 1500.0
 }
 ]
 }
 🤖 Endpoints principales
 • 
• 
• 
GET /api/bff/{codigoUnico} : Devuelve información de cliente y productos.
 GET /clientes/{codigo} : [Interno] Consulta al microservicio de cliente.
 GET /productos/{codigo} : [Interno] Consulta al microservicio de productos.
 🧳 Docker
 Para construir y levantar los servicios:
 docker compose build
 docker compose up-d
 2
Servicios expuestos:
 • 
• 
• 
Cliente Service: 
http://localhost:8081
 Producto Service: 
http://localhost:8082
 BFF Service: 
http://localhost:8083
 📑 Documentación OpenAPI
 Accede a Swagger UI en:
 http://localhost:8083/swagger-ui/index.html
 🔢 Variables de entorno clave (
 ejemplo BFF)
 application.properties
 server.port=${SERVER_PORT:8080}
 cliente.service.url=${CLIENTE_SERVICE_URL:http://localhost:8081/clientes}
 producto.service.url=${PRODUCTO_SERVICE_URL:http://localhost:8082/productos}
 spring.datasource.url=jdbc:mysql://mysql_db:3306/profinan?serverTimezone=UTC
 spring.datasource.username=root
 spring.datasource.password=Garithos27
 🎓 Buenas prácticas aplicadas
 • 
• 
• 
• 
• 
• 
• 
Principios SOLID
 Separación de responsabilidades
 Uso de patrones de diseño como DTO y Mapper
 Logging centralizado
 Pruebas con JUnit 5
 Encriptación de datos sensibles
 Dockerización modular
