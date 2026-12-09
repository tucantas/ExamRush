# Contrato de la API

Servidor: `http://localhost:8080` · Swagger UI: <http://localhost:8080/swagger/>

## Rutas (base `/dsaApp`)

| Método y ruta | Uso | Éxito |
|---|---|---|
| `POST /usuarios/registro` | `{nombre, email, password, password2}` (las dos contraseñas deben coincidir) | 201 |
| `POST /usuarios/login` | `{email, password}` | 200 |
| `GET /tienda/objetos` | Catálogo | 200 |
| `POST /tienda/compras` | `{jugadorId, objetoId, cantidad}` | 200 |
| `POST /tienda/devoluciones` | `{jugadorId, objetoId, cantidad}` | 200 |
| `GET /jugadores/{id}` | Perfil y saldo | 200 |
| `GET /jugadores/{id}/inventario` | Inventario | 200 |
| `GET /jugadores/{id}/partidas` | Últimas 10 partidas | 200 |
| `POST /partidas` | `{jugadorId, puntuacion, duracionSegundos}` | 201 |
| `GET /ranking?limite=10` | Mejores puntuaciones | 200 |

Errores: `400` datos incorrectos · `401` login incorrecto · `404` no existe · `409` email repetido,
saldo/existencias insuficientes o devolución no permitida. Formato: `{"status":409,"mensaje":"..."}`.

## Reglas provisionales

- Cada jugador empieza con 100 puntos de saldo.
- Nota de examen según la puntuación: 0–39 → 0 · 40–59 → 5 · 60–79 → 7 · 80–99 → 9 · 100 o más → 10.
