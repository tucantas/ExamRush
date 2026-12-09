# Exam Rush – EETAC Edition

Proyecto de grupo de DSA (EETAC). El backend sigue la plantilla del profesor
([rest-example](https://github.com/EETAC-ENTEL-DSA/rest-example)): **Jersey + Grizzly + Swagger**,
sin Spring, con las clases y la lógica hechas a mano.

| Carpeta | Qué hay |
|---|---|
| `backend/` | API REST (paquete `edu.upc.dsa`) y sus tests |
| `webapp/` | Páginas web (HTML + JavaScript separado en `webapp/js/`) y Swagger UI |
| `android/` | App Android (Java + Retrofit) |
| `docs/` | Contrato de la API y reparto del trabajo |

## Arrancar el backend y la web

1. Abrir la carpeta `backend/` en IntelliJ (detecta el `pom.xml`).
2. Ejecutar `backend/src/main/java/edu/upc/dsa/Main.java` (botón ▶).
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
├── services/                  Servicios REST con anotaciones de Swagger
└── util/PasswordUtils.java    Cifrado SHA-256 de las contraseñas
```

Los datos se guardan **en memoria** (listas de Java), como en la plantilla.
Las rutas de la API están en [docs/API.md](docs/API.md).

## GitHub Actions

`.github/workflows/backend.yml` ejecuta `mvn test` en `backend/` y `android.yml` compila la app en cada push.
