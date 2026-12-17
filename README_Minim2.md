# Mínimo 2 – Marc Sans (G4) – EJ4: Denuncias 17/12/2026

## Qué se pedía
- T1: En la app Android, una actividad con un formulario para notificar una denuncia.
- T2: En el backend, una ruta POST que reciba la denuncia y una ruta GET que devuelva un listado de denuncias dummy.

## Qué está implementado

### Backend
- `services/IssueService.java`
  - `POST /dsaApp/issue`: recibe la denuncia `{date, title, message, sender}`, la muestra por consola (log4j) y devuelve 201. Si falta el mensaje devuelve 400.
  - `GET /dsaApp/issue`: devuelve una lista de denuncias de ejemplo (dummy, sin base de datos).
- `domain/to/IssueTO.java`: la denuncia (date, title, message, sender).
- Las dos rutas salen en Swagger.

### Android
- `IssueActivity`: formulario con título y descripción. La fecha se pone sola (hoy) y el sender es el nombre del jugador que ha iniciado sesión. Al enviar se llama a `POST issue` con Retrofit.
- `IssuesActivity`: segunda pantalla que muestra las denuncias que devuelve `GET issue` con Retrofit.
- `ApiService`: `sendIssue` y `issues`. `ApiModels`: clase `Issue`.
- `MainActivity`: botón "Denunciar un abuso" en el menú (con sesión iniciada).

## Qué funciona
- Enviar una denuncia desde la app: sale el mensaje "Denuncia enviada." y la denuncia aparece en la consola del backend.
- Ver el listado de denuncias en la segunda pantalla.
- Errores: si faltan campos se avisa en la app; si la API no responde sale "No se pudo conectar con la API.".

## Qué queda pendiente
- Las denuncias no se guardan en la base de datos: el listado siempre es el mismo. El siguiente paso sería guardarlas en MariaDB.

