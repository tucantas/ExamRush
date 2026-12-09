using System;
using System.Collections;
using System.Text;
using UnityEngine;
using UnityEngine.Networking;

/// Llamadas a la API REST de Exam Rush desde Unity con UnityWebRequest.
/// Se usan corrutinas (IEnumerator) para no bloquear el juego mientras llega la respuesta.
public class ApiClient : MonoBehaviour
{
    // Editor/PC: localhost. Producción: http://dsaX.upc.edu:8080/dsaApp/
    public string baseUrl = "http://localhost:8080/dsaApp/";

    public IEnumerator Login(string email, string password, Action<Jugador> ok, Action<string> error)
    {
        var body = JsonUtility.ToJson(new LoginRequest { email = email, password = password });
        yield return Post("usuarios/login", body, json => ok(JsonUtility.FromJson<Jugador>(json)), error);
    }

    public IEnumerator Inventario(int jugadorId, Action<Inventario[]> ok, Action<string> error)
    {
        yield return Get("jugadores/" + jugadorId + "/inventario",
            json => ok(JsonUtility.FromJson<ListaInventario>("{\"items\":" + json + "}").items), error);
    }

    public IEnumerator GuardarPartida(int jugadorId, int puntuacion, int duracion, Action<Partida> ok, Action<string> error)
    {
        var body = JsonUtility.ToJson(new PartidaRequest { jugadorId = jugadorId, puntuacion = puntuacion, duracionSegundos = duracion });
        yield return Post("partidas", body, json => ok(JsonUtility.FromJson<Partida>(json)), error);
    }

    private IEnumerator Get(string ruta, Action<string> ok, Action<string> error)
    {
        using (var req = UnityWebRequest.Get(baseUrl + ruta))
        {
            yield return req.SendWebRequest();
            Responder(req, ok, error);
        }
    }

    private IEnumerator Post(string ruta, string json, Action<string> ok, Action<string> error)
    {
        using (var req = new UnityWebRequest(baseUrl + ruta, "POST"))
        {
            req.uploadHandler = new UploadHandlerRaw(Encoding.UTF8.GetBytes(json));
            req.downloadHandler = new DownloadHandlerBuffer();
            req.SetRequestHeader("Content-Type", "application/json");
            yield return req.SendWebRequest();
            Responder(req, ok, error);
        }
    }

    // Errores del backend: {"status": 401, "mensaje": "..."}
    private static void Responder(UnityWebRequest req, Action<string> ok, Action<string> error)
    {
        if (req.result == UnityWebRequest.Result.Success) { ok(req.downloadHandler.text); return; }
        string texto = req.downloadHandler != null ? req.downloadHandler.text : null;
        if (!string.IsNullOrEmpty(texto) && texto.Contains("mensaje")) error(JsonUtility.FromJson<ErrorApi>(texto).mensaje);
        else error("No se pudo conectar con la API (" + req.error + ")");
    }
}
