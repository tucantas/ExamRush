using UnityEngine;

/// Crea libros y distracciones en posiciones aleatorias mientras dura la partida.
public class Spawner : MonoBehaviour
{
    public GameObject libroPrefab;
    public GameObject distraccionPrefab;
    public float cadaSegundos = 0.6f;
    [Range(0, 1)] public float probabilidadLibro = 0.6f;
    public float anchoX = 7.5f;

    private float siguiente;

    void Update()
    {
        if (!GameManager.Instance.EnJuego || Time.time < siguiente) return;
        siguiente = Time.time + cadaSegundos;
        var prefab = Random.value < probabilidadLibro ? libroPrefab : distraccionPrefab;
        Instantiate(prefab, new Vector3(Random.Range(-anchoX, anchoX), transform.position.y, 0), Quaternion.identity);
    }
}
