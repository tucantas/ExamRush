# Exam Rush en Unity (primera versión)

Inicio del juego en Unity para la iteración 2. Misma partida que en Android
(45 s, libros +10, distracciones -5, ventajas de la tienda) y conectada a la misma API.

## Scripts (`Assets/Scripts/`)

| Script | Qué hace |
|---|---|
| `ApiClient.cs` | Llamadas a la API con `UnityWebRequest` (login, inventario, guardar partida) |
| `ApiModels.cs` | Clases `[Serializable]` con los mismos campos que el JSON de la API |
| `GameManager.cs` | Tiempo, puntos, ventajas de los objetos y guardar el resultado (`POST /partidas`) |
| `PlayerController.cs` | Movimiento del estudiante y choque con lo que cae |
| `FallingItem.cs` | Libro o distracción que cae |
| `Spawner.cs` | Crea libros y distracciones aleatorios |

## Montar la escena (Unity 2022 LTS o superior, plantilla 2D)

1. Crear un proyecto 2D y copiar la carpeta `Assets/Scripts` dentro de `Assets/`.
2. **Jugador**: Sprite cuadrado abajo (y = -4) + `BoxCollider2D` + `Rigidbody2D` (Body Type: Kinematic) + `PlayerController`.
3. **Prefabs** `Libro` y `Distraccion`: Sprite + `BoxCollider2D` con *Is Trigger* + `FallingItem` (marcar/desmarcar `esLibro`).
4. **Spawner**: GameObject vacío arriba (y = 6) + `Spawner`, arrastrar los dos prefabs.
5. **GameManager**: GameObject vacío + `ApiClient` + `GameManager`; arrastrar el `ApiClient` y un `Text` de la UI.
6. Arrancar el backend (`Main.java`) y darle a Play. Al acabar se guarda la partida y sale en el ranking de la web.

El `jugadorId` está puesto a mano en el inspector; en la siguiente iteración se hará el login desde Unity
(`ApiClient.Login` ya está preparado).
