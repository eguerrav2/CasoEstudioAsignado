package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs;

import java.util.Objects;

public class Estadisticas {
    private final int numGoles;
    private final int numPartidosJugados;
    private final int numPartidosGanados;
    private final int numCampeonatos;
    private final int numExpulsiones;
    private final int numEmpates;

    public Estadisticas() {
        this(0, 0, 0, 0, 0, 0);
    }

    public Estadisticas(int numGoles, int numPartidosJugados, int numPartidosGanados,
                        int numCampeonatos, int numExpulsiones, int numEmpates) {
        validarEstadisticas(numGoles, numPartidosJugados, numPartidosGanados,
                numCampeonatos, numExpulsiones, numEmpates);

        this.numGoles = numGoles;
        this.numPartidosJugados = numPartidosJugados;
        this.numPartidosGanados = numPartidosGanados;
        this.numCampeonatos = numCampeonatos;
        this.numExpulsiones = numExpulsiones;
        this.numEmpates = numEmpates;
    }

    private void validarEstadisticas(int goles, int jugados, int ganados,
                                     int campeonatos, int expulsiones, int empates) {
        if (goles < 0 || jugados < 0 || ganados < 0 ||
                campeonatos < 0 || expulsiones < 0 || empates < 0) {
            throw new IllegalArgumentException("Las estadísticas no pueden ser negativas");
        }
        if (ganados > jugados) {
            throw new IllegalArgumentException(
                    "Los partidos ganados no pueden ser mayores a los jugados"
            );
        }
        if (empates > jugados) {
            throw new IllegalArgumentException(
                    "Los empates no pueden ser mayores a los partidos jugados"
            );
        }
    }

    public Estadisticas agregarPartido(String resultado, int goles) {
        if (goles < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos");
        }

        int nuevosGanados = numPartidosGanados + (resultado.equals("GANADO") ? 1 : 0);
        int nuevosEmpates = numEmpates + (resultado.equals("EMPATE") ? 1 : 0);

        return new Estadisticas(
                numGoles + goles,
                numPartidosJugados + 1,
                nuevosGanados,
                numCampeonatos,
                numExpulsiones,
                nuevosEmpates
        );
    }

    public Estadisticas agregarCampeonato() {
        return new Estadisticas(numGoles, numPartidosJugados, numPartidosGanados,
                numCampeonatos + 1, numExpulsiones, numEmpates);
    }

    public Estadisticas agregarExpulsion() {
        return new Estadisticas(numGoles, numPartidosJugados, numPartidosGanados,
                numCampeonatos, numExpulsiones + 1, numEmpates);
    }

    public int getNumGoles() { return numGoles; }
    public int getNumPartidosJugados() { return numPartidosJugados; }
    public int getNumPartidosGanados() { return numPartidosGanados; }
    public int getNumCampeonatos() { return numCampeonatos; }
    public int getNumExpulsiones() { return numExpulsiones; }
    public int getNumEmpates() { return numEmpates; }
    public int getNumPartidosPerdidos() {
        return numPartidosJugados - numPartidosGanados - numEmpates;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estadisticas that = (Estadisticas) o;
        return numGoles == that.numGoles && numPartidosJugados == that.numPartidosJugados &&
                numPartidosGanados == that.numPartidosGanados && numCampeonatos == that.numCampeonatos &&
                numExpulsiones == that.numExpulsiones && numEmpates == that.numEmpates;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numGoles, numPartidosJugados, numPartidosGanados,
                numCampeonatos, numExpulsiones, numEmpates);
    }
}


