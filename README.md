# Exam Rush – EETAC Edition

Proyecto de grupo de DSA (EETAC). El backend está hecho con **Jersey + Grizzly + Swagger**,
sin Spring, con las clases y la lógica hechas a mano.

| Carpeta | Qué hay |
|---|---|
| `backend/` | API REST (paquete `edu.upc.dsa`) y sus tests |
| `webapp/` | Páginas web (HTML + JavaScript separado en `webapp/js/`) y Swagger UI |
| `android/` | App Android (Java + Retrofit) |
| `unity/` | Primera versión del juego en Unity (scripts C#) |
| `docs/` | Contrato de la API, ORM, despliegue y reparto del trabajo |

## Arrancar el backend y la web

1. Abrir la carpeta `backend/` en IntelliJ (detecta el `pom.xml`).
2. Ejecutar `backend/src/main/java/edu/upc/dsa/Main.java` (botón ▶),
   o desde la raíz del repo: `./start_server.sh` (Windows: `start_server.bat`).
3. Abrir en el navegador:
   - Web: <http://localhost:8080/>
   - Swagger: <http://localhost:8080/swagger/>
   - API: <http://localhost:8080/dsaApp/>

Tests: desde `backend/`, `mvn test`.

## Arrancar Android

Abrir `android/` con Android Studio. Primero arrancar el backend; en el emulador
`10.0.2.2` es el ordenador, así que la app llama a `http://10.0.2.2:8080/dsaApp/`.
En un móvil real, cambiar `BASE_URL` en `ApiClient.java` por la IP del ordenador.

## Estructura del backend

```
backend/src/main/java/edu/upc/dsa/
├── Main.java                  Arranca Grizzly, la API (/dsaApp) y la web (../webapp)
├── MyExceptionMapper.java     Errores no controlados -> JSON {status, mensaje}
├── domain/
│   ├── models/                Jugador, Objeto, Partida, Inventario
│   ├── repository/            ExamRushManager (interfaz) + ExamRushManagerImpl (Singleton en memoria)
│   ├── requests/              Lo que recibe la API (RegistroRequest, LoginRequest, ...)
│   └── to/                    Lo que devuelve la API (JugadorTO sin contraseña, RankingTO, ErrorTO, ...)
├── exceptions/                Una excepción por cada error, con su código HTTP
├── services/                  Servicios REST con anotaciones de Swagger (+ CorsFilter)
├── db/DBUtils.java            Conexión JDBC a MariaDB
├── orm/                       ORM: Session, FactorySession, dao/ (JugadorDAO) y util/ (QueryHelper, ObjectHelper)
└── util/                      PasswordUtils (SHA-256) y Validaciones (validaciones de servidor)
```

Los datos se guardan **en memoria** (listas de Java). El registro también se guarda en
**MariaDB** si está arrancada (ORM propio con DAO): ver [docs/ORM.md](docs/ORM.md).
Despliegue en la máquina de producción: [docs/DESPLIEGUE.md](docs/DESPLIEGUE.md).
Las rutas de la API están en [docs/API.md](docs/API.md).

## GitHub Actions

`.github/workflows/backend.yml` ejecuta `mvn test` en `backend/` y `android.yml` compila la app en cada push.
