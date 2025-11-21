package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response;

public class EstadisticasResponse {
    private int numGoles;
    private int numPartidosJugados;
    private int numPartidosGanados;
    private int numCampeonatos;
    private int numExpulsiones;
    private int numEmpates;
    private int numPartidosPerdidos;

    public EstadisticasResponse() {}

    public int getNumGoles() { return numGoles; }
    public void setNumGoles(int numGoles) { this.numGoles = numGoles; }
    public int getNumPartidosJugados() { return numPartidosJugados; }
    public void setNumPartidosJugados(int numPartidosJugados) { this.numPartidosJugados = numPartidosJugados; }
    public int getNumPartidosGanados() { return numPartidosGanados; }
    public void setNumPartidosGanados(int numPartidosGanados) { this.numPartidosGanados = numPartidosGanados; }
    public int getNumCampeonatos() { return numCampeonatos; }
    public void setNumCampeonatos(int numCampeonatos) { this.numCampeonatos = numCampeonatos; }
    public int getNumExpulsiones() { return numExpulsiones; }
    public void setNumExpulsiones(int numExpulsiones) { this.numExpulsiones = numExpulsiones; }
    public int getNumEmpates() { return numEmpates; }
    public void setNumEmpates(int numEmpates) { this.numEmpates = numEmpates; }
    public int getNumPartidosPerdidos() { return numPartidosPerdidos; }
    public void setNumPartidosPerdidos(int numPartidosPerdidos) { this.numPartidosPerdidos = numPartidosPerdidos; }
}