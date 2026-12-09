# ORM y base de datos (MariaDB)

Primera versión del ORM (conexión JDBC + DAO).
La aplicación sigue usando el gestor en memoria, pero **el registro ya se guarda también en MariaDB** si está arrancada (`ExamRushManagerImpl.guardarEnBaseDeDatos`). El ORM se prueba con `OrmDemo` y `JugadorDAOTest`.

## Piezas

| Clase | Qué hace |
|---|---|
| `db/DBUtils` | Datos de conexión (variables de entorno `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASS`) y `getConnection()` con timeouts |
| `orm/FactorySession` | Abre una `Session` con una conexión JDBC nueva |
| `orm/Session`, `orm/SessionImpl` | CRUD genérico: `save` (INSERT), `get`, `update`, `delete`, `findAll`, `query` |
| `orm/util/QueryHelper` | Construye el SQL a partir de la clase (tabla = clase, columnas = atributos) |
| `orm/util/ObjectHelper` | Reflexión: lista atributos y llama a getters/setters de cualquier objeto |
| `orm/dao/IJugadorDAO`, `orm/dao/JugadorDAOImpl` | DAO de jugadores con el patrón abrir sesión → operación → cerrar |
| `orm/dao/OrmDemo` | `main` para enseñar la conexión y el insert |

## Ponerlo en marcha en local

```bash
sudo apt install mariadb-server        # Windows/Mac: instalador de mariadb.org
sudo mariadb < backend/db/schema.sql   # crea BD examrush, usuario examrush/examrush y tablas
```

Luego en IntelliJ: ejecutar `edu.upc.dsa.orm.dao.OrmDemo` (▶). Debe salir `INSERT hecho. Nuevo jugador con id N`.
Comprobarlo en la BD: `mariadb -u examrush -pexamrush examrush -e "SELECT * FROM Jugador;"`

`mvn test` ejecuta también `JugadorDAOTest`; sin MariaDB aparece como *skipped* (por eso el CI sigue en verde).
