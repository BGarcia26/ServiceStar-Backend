# Service Star – Backend (API REST)

API de Service Star en **Spring Boot 4 + Java 21 + Spring Data JPA + MySQL + Flyway + Spring Security (JWT) + Swagger**.
La usa el frontend en React: **https://github.com/BGarcia26/ServiceStar-Frontend**

## Requisitos

- JDK 21
- MySQL 8 (por ejemplo, el de **Laragon**)

## Cómo ejecutarlo (puerto 8082)

La base de datos `servicestar` se crea sola y **Flyway** crea las tablas al iniciar.
El usuario y la contraseña de MySQL se pasan como variables de entorno (no se guardan en el repositorio):

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="tu_contraseña"   # si root no tiene contraseña, omite esta línea
.\mvnw.cmd spring-boot:run
```

| Variable | Valor por defecto | Para qué sirve |
|---|---|---|
| `DB_HOST` / `DB_PORT` | `localhost` / `3306` | Servidor MySQL |
| `DB_USERNAME` / `DB_PASSWORD` | `root` / (vacía) | Credenciales de MySQL |
| `JWT_SECRET` | clave de desarrollo | Clave para firmar los tokens (mínimo 32 caracteres) |
| `JWT_EXPIRACION_MINUTOS` | `120` | Duración del token (se puede bajar a 3 para mostrar la renovación) |
| `ADMIN_PASSWORD` | `Admin123*` | Contraseña del administrador inicial |

- **Swagger:** http://localhost:8082/swagger-ui.html
- **Pruebas de integración:** `.\mvnw.cmd test` (usan H2 en memoria, no necesitan MySQL)

## Usuarios

| Rol | Cómo se obtiene | Qué puede hacer |
|---|---|---|
| Visitante | — | Ver el catálogo y enviar el formulario de contacto |
| `CLIENTE` | `POST /api/auth/registro` | Ver sus propios requerimientos |
| `ADMIN` | Se crea al iniciar la API: `admin@servicestar.cl` / `Admin123*` (solo desarrollo) | Gestionar requerimientos y catálogo |

## Endpoints

| Método | Endpoint | Acceso | Descripción |
|---|---|---|---|
| POST | `/api/auth/registro` | Público | Crea una cuenta CLIENTE y devuelve un JWT |
| POST | `/api/auth/login` | Público | Valida credenciales y devuelve un JWT |
| GET | `/api/auth/perfil` | Con token | Datos del usuario del token |
| POST | `/api/auth/renovar` | Con token vigente | Entrega un token nuevo con una nueva fecha de expiración |
| POST | `/api/contactos` | Público | Crea un requerimiento (formulario de contacto) |
| GET | `/api/contactos` | ADMIN | Lista todos los requerimientos |
| GET | `/api/contactos/mios` | CLIENTE, ADMIN | Requerimientos del usuario del token |
| GET | `/api/contactos/{id}` | ADMIN | Obtiene un requerimiento |
| PUT | `/api/contactos/{id}` | ADMIN | Actualiza un requerimiento |
| PUT | `/api/contactos/{id}/estado` | ADMIN | Cambia el estado (`PENDIENTE` / `ATENDIDO`) |
| DELETE | `/api/contactos/{id}` | ADMIN | Elimina un requerimiento |
| GET | `/api/productos` | Público | Catálogo de la tienda |
| GET | `/api/productos/{id}` | Público | Detalle de un producto |
| POST | `/api/productos` | ADMIN | Agrega un producto |
| PUT | `/api/productos/{id}` | ADMIN | Actualiza un producto |
| DELETE | `/api/productos/{id}` | ADMIN | Elimina un producto |

Las rutas protegidas reciben el header `Authorization: Bearer <token>`.
Errores: `400` datos inválidos (con el mensaje de cada campo), `401` sin token o token inválido,
`403` rol sin permiso, `404` no existe, `409` correo ya registrado.

## Estructura (`src/main/java/cl/servicestar/api`)

```
controller/   ContactoController, ProductoController, AuthController → endpoints REST
service/      ContactoService, ProductoService, AuthService, TokenService → lógica de negocio y JWT
repository/   ContactoRepository, ProductoRepository, UsuarioRepository → acceso a datos (Spring Data JPA)
model/        Contacto, Producto, Usuario                   → entidades (tablas contacto, producto y usuario)
dto/          *Request / *Response                          → datos que entran y salen, con validaciones
config/       SecurityConfig, OpenApiConfig, DatosIniciales → roles y JWT, Swagger y admin inicial
exception/    ManejadorErrores + excepciones                → errores en formato JSON
resources/db/migracion/   V1 a V5                           → migraciones Flyway
```
