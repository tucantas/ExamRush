using UnityEngine;

/// Libro (+10) o distracción (-5) que cae desde arriba.
public class FallingItem : MonoBehaviour
{
    public bool esLibro = true;
    public float velocidad = 3f;

    void Update()
    {
        transform.Translate(Vector3.down * velocidad * Time.deltaTime);
        if (transform.position.y < -6f) Destroy(gameObject);
    }
}
