using UnityEngine;

/// El estudiante: se mueve a izquierda/derecha con las flechas, A/D o arrastrando el dedo/ratón.
public class PlayerController : MonoBehaviour
{
    public float velocidad = 8f;
    public float limiteX = 7.5f;

    void Update()
    {
        float x = transform.position.x + Input.GetAxis("Horizontal") * velocidad * Time.deltaTime;
        if (Input.GetMouseButton(0))
            x = Camera.main.ScreenToWorldPoint(Input.mousePosition).x;
        transform.position = new Vector3(Mathf.Clamp(x, -limiteX, limiteX), transform.position.y, 0);
    }

    // Los objetos que caen tienen Collider2D con "Is Trigger" y Rigidbody2D
    void OnTriggerEnter2D(Collider2D other)
    {
        var item = other.GetComponent<FallingItem>();
        if (item == null) return;
        GameManager.Instance.Recoger(item.esLibro);
        Destroy(other.gameObject);
    }
}
