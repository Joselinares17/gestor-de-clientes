# Gestor de clientes con JDBC y DAO

---

## Descripción

Este proyecto es una aplicación de consola en Java que demuestra cómo gestionar entidades `Customer` en una base de datos PostgreSQL mediante JDBC, DAO (Data Access Object) y un servicio intermedio. Permite crear, consultar, actualizar y eliminar clientes, gestionando la conexión a la base de datos de forma centralizada.

---

## Tecnologías

- Java 17+
- PostgreSQL 16.6
- JDBC
- Hibernate Annotations (solo para la entidad)
- Maven (u otro gestor de dependencias)

---

## Requisitos Previos

1. Tener instalado Java 17 o superior.
2. Tener PostgreSQL en ejecución y accesible en `jdbc:postgresql://localhost:5432/db_test`.
3. Crear la base de datos y la tabla `clientes` con el siguiente esquema SQL:

   ```sql
   CREATE TABLE clientes (
       id SERIAL PRIMARY KEY,
       nombre VARCHAR(100) NOT NULL,
       apellido VARCHAR(100) NOT NULL,
       email VARCHAR(100) UNIQUE NOT NULL,
       telefono CHAR(9) NOT NULL
   );
   ```

4. **Configurar las credenciales en `JDBCConnectionManager`:**

   ```java
   private final static String DB_URL = "jdbc:postgresql://localhost:5432/db_test";
   private final static String DB_USERNAME = "miusuario";
   private final static String DB_PASSWORD = "mipassword";
   ```
---

## Clases Principales

### `JDBCConnectionManager`

- Gestiona la conexión única a la base de datos.
- Métodos:
    - `public static Connection getConnection() throws SQLException` — Obtiene una nueva conexión.
    - `public static void closeConnection()` — Cierra la conexión si existe.

### `Customer` (Entidad)

- Anotaciones JPA para mapear la tabla `clientes`.
- Validaciones en setters:
    - `name`, `lastName` no pueden estar vacíos.
    - `email` debe cumplir formato de correo.
    - `phone` debe ser un número de 9 dígitos.
- Overrides:
    - `toString()` para impresión legible.
    - `equals()` y `hashCode()` basados en email.

### `CustomerDAOJDBC` (DAO)

- Implementa `CustomerDAO` con operaciones CRUD:
    - `save(Customer customer)` — Inserta un cliente (si no tiene ID).
    - `findAll()` — Devuelve lista de todos los clientes.
    - `findByEmail(String email)` — Busca cliente por email.
    - `deleteByName(String name)` — Elimina cliente por nombre.
    - `existsByName(String name)` — Verifica existencia por nombre.
- Método auxiliar:
    - `buildCustomer(ResultSet rs)` — Construye objeto `Customer` a partir del `ResultSet`.

### `CustomerService` (Servicio)

- Encapsula la lógica del dominio y validaciones adicionales:
    - Verifica unicidad de email antes de guardar o actualizar.
    - Lanza excepciones descriptivas en errores de negocio.

### `Clase principal (Main)`

- Punto de entrada de la aplicación.
- Ejecuta varios casos de uso:
    1. Creación inicial de clientes.
    2. `findAll()` para listar clientes.
    3. `findByEmail()` para buscar un cliente.
    4. Actualización de un cliente existente.
    5. Eliminación con `deleteByName()`.
    6. Listado final y cierre de conexión.  
