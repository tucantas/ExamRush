using System;

// Mismos campos que el JSON de la API del backend.
// JsonUtility de Unity necesita [Serializable] y atributos públicos con el mismo nombre.
[Serializable] public class LoginRequest { public string email; public string password; }
[Serializable] public class Jugador { public int id; public string nombre; public string email; public double saldo; }
[Serializable] public class PartidaRequest { public int jugadorId; public int puntuacion; public int duracionSegundos; }
[Serializable] public class Partida { public int id; public int jugadorId; public int puntuacion; public double notaExamen; public string fecha; }
[Serializable] public class Inventario { public int jugadorId; public int objetoId; public string nombreObjeto; public int cantidad; }
[Serializable] public class ErrorApi { public int status; public string mensaje; }

// JsonUtility no lee arrays sueltos: se envuelven en {"items": [...]}
[Serializable] public class ListaInventario { public Inventario[] items; }
