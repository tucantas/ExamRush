using UnityEngine;
using UnityEngine.UI;

/// Controla la partida: tiempo, puntos, ventajas de los objetos de la tienda y guardar el resultado en la API.
/// Mismas reglas que la partida de Android: 45 s, libros +10, distracciones -5.
public class GameManager : MonoBehaviour
{
    public static GameManager Instance { get; private set; }

    public ApiClient api;
    public Text textoHud;          // UI > Legacy > Text
    public int jugadorId = 1;      // de momento a mano; más adelante saldrá del login
    public int duracionBase = 45;

    public bool EnJuego { get; private set; }
    private int puntos;
    private float tiempoRestante;
    private int duracionTotal;
    private bool escudo, apuntes;

    void Awake() { Instance = this; }

    void Start()
    {
        // Ventajas según el inventario (los objetos no dan puntos, dan ventajas)
        StartCoroutine(api.Inventario(jugadorId, items =>
        {
            bool cafe = false;
            foreach (var i in items)
            {
                string n = i.nombreObjeto.ToLower();
                if (n.Contains("caf")) cafe = true;
                if (n.Contains("apuntes")) apuntes = true;
                if (n.Contains("cuaderno")) escudo = true;
            }
            Empezar(cafe);
        }, error => { Debug.LogWarning(error); Empezar(false); }));
    }

    void Empezar(bool cafe)
    {
        duracionTotal = duracionBase + (cafe ? 10 : 0);
        tiempoRestante = duracionTotal;
        puntos = 0;
        EnJuego = true;
    }

    void Update()
    {
        if (!EnJuego) return;
        tiempoRestante -= Time.deltaTime;
        textoHud.text = $"Tiempo: {Mathf.CeilToInt(tiempoRestante)}   Puntos: {puntos}" + (escudo ? "   [escudo]" : "");
        if (tiempoRestante <= 0) Terminar();
    }

    public void Recoger(bool esLibro)
    {
        if (!EnJuego) return;
        bool apuntesActivos = apuntes && duracionTotal - tiempoRestante < 10;
        if (esLibro) puntos += apuntesActivos ? 20 : 10;
        else if (escudo) escudo = false;
        else puntos = Mathf.Max(0, puntos - 5);
    }

    void Terminar()
    {
        EnJuego = false;
        textoHud.text = "Guardando partida...";
        StartCoroutine(api.GuardarPartida(jugadorId, puntos, duracionTotal,
            p => textoHud.text = $"Fin del examen. Puntos: {puntos} · Nota: {p.notaExamen}",
            error => textoHud.text = $"Puntos: {puntos} · {error}"));
    }
}
