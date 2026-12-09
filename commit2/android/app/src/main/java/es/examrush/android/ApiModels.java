package es.examrush.android;

import java.util.List;

public final class ApiModels {
    private ApiModels() {}
    // El backend pide la contraseña dos veces (password y password2) y comprueba que coinciden
    public static class Registro { public String nombre, email, password, password2; public Registro(String n,String e,String p,String p2){nombre=n;email=e;password=p;password2=p2;} }
    public static class Login { public String email, password; public Login(String e,String p){email=e;password=p;} }
    public static class Movimiento { public long jugadorId, objetoId; public int cantidad; public Movimiento(long j,long o,int c){jugadorId=j;objetoId=o;cantidad=c;} }
    // El backend exige la duración de la partida (1-300 s); la partida de Android dura 45 s
    public static class PartidaRequest { public long jugadorId; public int puntuacion, duracionSegundos; public PartidaRequest(long j,int p){this(j,p,45);} public PartidaRequest(long j,int p,int d){jugadorId=j;puntuacion=p;duracionSegundos=d;} }
    public static class Jugador { public long id; public String nombre,email; public double saldo; }
    // Los objetos no dan puntos: cada uno da una ventaja en la partida (campo "ventaja" del backend)
    public static class Objeto { public long id; public String nombre,descripcion,ventaja; public double precio; public int existencias; public String toString(){return nombre+" · "+precio+" puntos · stock "+existencias;} }
    public static class Inventario { public long jugadorId,objetoId; public String nombreObjeto; public int cantidad; public String toString(){return nombreObjeto+" · "+cantidad;} }
    public static class Mensaje { public String mensaje; public Jugador jugador; public Inventario inventario; }
    public static class Partida { public long id,jugadorId; public int puntuacion; public double notaExamen; public String fecha; }
    public static class Ranking { public int puesto; public String nombre; public int puntuacion; }
    // Errores del backend: {"status": 409, "mensaje": "..."}
    public static class Error { public int status; public String mensaje; }
}
