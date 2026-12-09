package edu.upc.dsa.orm.dao;

import edu.upc.dsa.domain.models.Jugador;

import java.util.List;

/** Acceso a los jugadores guardados en MariaDB. */
public interface IJugadorDAO {
    int addJugador(String nombre, String email, String passwordHash);
    Jugador getJugador(int jugadorId);
    Jugador getJugadorByEmail(String email);
    List<Jugador> getJugadores();
    void updateSaldo(int jugadorId, double saldo);
    void deleteJugador(int jugadorId);
}
