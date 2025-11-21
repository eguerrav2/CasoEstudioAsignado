package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.eventos;

public class PartidoRegistradoEvent extends DomainEvent {
    private final String equipoId;
    private final String resultado;
    private final int goles;

    public PartidoRegistradoEvent(String equipoId, String resultado, int goles) {
        super();
        this.equipoId = equipoId;
        this.resultado = resultado;
        this.goles = goles;
    }

    public String getEquipoId() { return equipoId; }
    public String getResultado() { return resultado; }
    public int getGoles() { return goles; }

    @Override
    public String getEventType() { return "PartidoRegistrado"; }
}
