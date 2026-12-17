# Final_Exam_Axity
# Sistema de Renta de Vehículos — Backend API

API REST desarrollada con **Java 21**, **Spring Boot 4.2**, **Spring Data JPA / Hibernate** y **PostgreSQL 17** (Docker) para la gestión de un catálogo de vehículos disponibles y el registro de rentas.

---

## Tabla de Contenidos

1. [Arquitectura y Tecnologías](#arquitectura-y-tecnologías)
2. [Estructura del Proyecto](#estructura-del-proyecto)
3. [Prerrequisitos](#prerrequisitos)
4. [Instalación y Ejecución Local](#instalación-y-ejecución-local)
5. [Modelo de Base de Datos y Datos Iniciales](#modelo-de-base-de-datos-y-datos-iniciales)
6. [Endpoints Disponibles](#endpoints-disponibles)
7. [Decisiones de Arquitectura Clave](#decisiones-de-arquitectura-clave)
8. [Solución de Problemas Comunes](#solución-de-problemas-comunes)

---

## Arquitectura y Tecnologías

| Capa | Tecnología |
| --- | --- |
| **Lenguaje** | Java 21 |
| **Framework** | Spring Boot `4.2.0` (`spring-boot-starter-webmvc`, `data-jpa`, `validation`, `security`, `oauth2-resource-server`) |
| **Seguridad / JWT** | Spring Security + `jjwt` (`0.12.6`) |
| **Persistencia** | Hibernate ORM + Spring Data JPA + HikariCP |
| **Base de Datos** | PostgreSQL 17 (orquestado con Docker Compose) |
| **Build Tool** | Maven Wrapper (`./mvnw` / `mvnw.cmd`) |
| **Utilidades** | Lombok |

---

## Estructura del Proyecto

```text
Final_Exam_Axity/
├── backend/
│   ├── src/main/java/com/axity/rentavehiculos/
│   │   ├── config/          # Configuración de seguridad
│   │   ├── controller/      # Adaptadores HTTP (VehiculoController, RentaController)
│   │   ├── dto/             # Records de entrada/salida y validaciones Jakarta
│   │   ├── model/           # Entidades JPA y Enums (Vehiculo, Categoria, Cliente, Renta)
│   │   ├── repository/      # Repositorios Spring Data JPA y queries JPQL
│   │   ├── service/         # Lógica de negocio y transacciones (@Transactional)
│   │   └── RentaVehiculosApiApplication.java
│   ├── src/main/resources/
│   │   └── application.yaml # Configuración de DataSource, JPA y logging
│   ├── mvnw / mvnw.cmd
│   └── pom.xml
├── db/
│   ├── compose.yaml         # Contenedor PostgreSQL 17 con healthcheck
│   ├── init.sql             # DDL de tablas, restricciones CHECK e índices
│   └── save_data.sql        # Datos semilla (categorías, vehículos, clientes, rentas, empleados)
├── frontend/                # Proyecto frontend (en desarrollo)
│   ├── src/app/.            # Aplicacion web en Angular puerto 4200
│   └── proxy.conf.json.     # Redirecciona /api. del localhost:8080
└── README.md
```

---

## Prerrequisitos

Asegúrate de tener instalado en tu computadora:

- **Git**
- **Docker Desktop** (o Docker Engine + Docker Compose)
- **JDK 21** (`java -version`)
- **Node.js (LTS)** y **npm**
- **Postman**, **Thunder Client** o `curl` para probar los endpoints

> No es necesario instalar Maven de forma global; el proyecto incluye el **Maven Wrapper** (`./mvnw` en macOS/Linux y `mvnw.cmd` en Windows).

---

## Instalación y Ejecución Local

### 1. Clonar el repositorio

```bash
git clone https://github.com/PaoAJ/Final_Exam_Axity.git
cd Final_Exam_Axity
```

### 2. Levantar la Base de Datos (PostgreSQL 17 con Docker)

Entra a la carpeta `db/` y levanta el contenedor en segundo plano:

```bash
cd db
docker compose up -d
```

Docker creará automáticamente la base de datos y ejecutará en orden:
1. `init.sql` (tablas, llaves foráneas, restricciones `CHECK` e índices).
2. `save_data.sql` (datos iniciales de prueba).

Para verificar que el contenedor esté saludable (`healthy`):

```bash
docker compose ps
```

**Credenciales de conexión local:**

| Parámetro | Valor |
| --- | --- |
| **Host** | `localhost` |
| **Puerto** | `5432` |
| **Base de datos** | `postgres` |
| **Usuario** | `postgres` |
| **Contraseña** | `admin123` |
| **JDBC URL** | `jdbc:postgresql://localhost:5432/postgres` |

### 3. Ejecutar el Backend (Spring Boot)

Desde la raíz del proyecto, entra a `backend/` y arranca la aplicación:

- **macOS / Linux:**
  ```bash
  cd ../backend
  ./mvnw spring-boot:run
  ```
- **Windows (PowerShell / CMD):**
  ```bat
  cd ..\backend
  mvnw.cmd spring-boot:run
  ```

La API quedará escuchando en: **`http://localhost:8080`**

### 4. Ejecutar el Frontend (Angular)

En la terminal desde `frontend/` :

- **macOS / Linux:**
  ```bash
    cd frontend
    npm install
    npx ng serve --proxy-config proxy.conf.json
  ```

Abre **`http://localhost:4200`** en tu navegador. El archivo `proxy.conf.json` redirige las llamadas `/api/...` al backend en `http://localhost:8080`

---

## Modelo de Base de Datos y Datos Iniciales

El esquema está definido en `db/init.sql` usando nombres de tablas en plural:

| Tabla | Descripción | Datos semilla (`save_data.sql`) |
| --- | --- | --- |
| `empleados` | Usuarios del sistema con rol fijo `'EMPLOYEE'` y contraseñas hasheadas con BCrypt | 6 empleados |
| `categorias` | Categorías (`Economico`, `Sedan`, `SUV`) con `tarifa_diaria` | 3 categorías |
| `vehiculos` | Flotilla con `estado_actual` (`DISPONIBLE`, `RENTADO`, `MANTENIMIENTO`) | 20 vehículos |
| `clientes` | Datos de clientes (`nombre_completo`, `direccion`, `fecha_nacimiento`, `telefono`) | 8 clientes |
| `rentas` | Registro histórico/activo de rentas con `tarifa_diaria` y `total` como *snapshot* | 10 rentas |

---

## Endpoints Disponibles

### 1. Listar vehículos disponibles

Obtiene el catálogo de vehículos cuyo `estado_actual` sea `DISPONIBLE`, incluyendo su categoría y tarifa diaria mediante una consulta `JOIN FETCH`.

- **Método:** `GET`
- **URL:** `http://localhost:8080/api/vehiculos/disponibles`
- **Respuesta esperada:** `200 OK`

```bash
curl http://localhost:8080/api/vehiculos/disponibles
```

### 2. Crear una renta

Registra una nueva renta dentro de una única transacción ACID (`@Transactional`). Permite **elegir un cliente existente** (`clienteId`) o **registrar uno nuevo** (`nuevoCliente`), pero no ambos ni ninguno.

- **Método:** `POST`
- **URL:** `http://localhost:8080/api/rentas`
- **Headers:** `Content-Type: application/json`
- **Respuesta esperada:** `201 Created`

#### Opción A: Con cliente existente

```json
{
  "vehiculoId": 1,
  "clienteId": 1,
  "fechaInicio": "2026-12-17",
  "fechaFin": "2026-12-20"
}
```

#### Opción B: Con cliente nuevo

```json
{
  "vehiculoId": 5,
  "nuevoCliente": {
    "nombreCompleto": "Ana López Pérez",
    "direccion": "Av. Reforma 123, CDMX",
    "fechaNacimiento": "1995-04-12",
    "telefono": "5512345678"
  },
  "fechaInicio": "2026-12-17",
  "fechaFin": "2026-12-20"
}
```

###  3. Listar Clientes

Lista todos los clientes ordenados alfabeticamente por nombre. Habia pensado antes usar solo el clienteId en la seleccion, pero no me gusto mucho la decision por lo que decidi crear el repository, el service y el controllador asi como dto para solo listar y que se vea en la interfaz el nombre del cliente.

- **Método:** `GET`
- **URL:** `http://localhost:8080/api/clientes`
- **Respuesta esperada:** `200 OK`

```bash
curl http://localhost:8080/api/clientes
```

### 4. Finalizar una renta

Este endpoint finaliza una renta en estado `ACTIVA` y devuelve el campo de la tabla vehiculo a `DISPONIBLE`

- **Método:** `PATCH`
- **URL:** `http://localhost:8080/api/rentas/{id_renta}/finalizar`
- **Headers:** `Content-Type: application/json`
- **Respuesta esperada:** `200 OK`

#### Ejemplo de respuesta esperada

```json
{
  "rentaId": 11,
  "estadoRenta": "FINALIZADA",
  "vehiculoId": 7,
  "placa": "ABC-107-A",
  "estadoVehiculo": "DISPONIBLE"
}
```

---

## Decisiones de Arquitectura Clave

- **Transición atómica sin estado `APARTADO`:** En lugar de bloquear vehículos en un estado intermedio antes de llenar el formulario (lo que genera estados huérfanos si el usuario cierra la pestaña), el sistema realiza un `UPDATE` condicional atómico directamente de `DISPONIBLE` → `RENTADO` al confirmar `POST /api/rentas`. Esto evita condiciones de carrera (*race conditions*) en escenarios concurrentes.
- **Consistencia de `Persistence Context`:** Las consultas `@Modifying` en `VehiculoRepository` utilizan `clearAutomatically = true` para evitar lecturas desactualizadas en la caché de primer nivel de Hibernate tras un `UPDATE` JPQL.
- **Cálculo monetario en servidor:** Tanto la `tarifa_diaria` como el `total` de la renta se calculan exclusivamente en el backend usando `BigDecimal` y se almacenan como instantánea (*snapshot*) en la tabla `rentas`.
- **Integridad de esquema:** La aplicación usa `ddl-auto: validate` para garantizar que las entidades JPA coincidan estrictamente con `db/init.sql`.

- **Diseño Frontend:** Para el diseño de del front me inspire en una pagina de renta de automoviles: `https://www.uber.com/mx/en/r/cities/car-rentals/cuautitlan-izcalli-em-mx/`

- **Contaseña para login:** username: `paola` password: `paola123`

---

## Solución de Problemas Comunes

### El puerto `5432` ya está en uso
Si ya tienes PostgreSQL instalado localmente en tu máquina, detén el servicio local o cambia el mapeo de puertos en `db/compose.yaml` (ej. `"5433:5432"`) y actualiza `application.yaml`.

### El puerto `8080` ya está en uso (macOS / Linux)
```bash
lsof -i :8080
kill -9 <PID>
```

### Reiniciar la base de datos desde cero
Si modificaste `init.sql` o `save_data.sql` y necesitas recargar las tablas limpias:

```bash
cd db
docker compose down -v
docker compose up -d
```
*(La bandera `-v` elimina el volumen `postgres_data` para que Docker vuelva a ejecutar los scripts de inicialización).*

### Error `Permission denied: ./mvnw` en macOS / Linux
```bash
chmod +x backend/mvnw
```

