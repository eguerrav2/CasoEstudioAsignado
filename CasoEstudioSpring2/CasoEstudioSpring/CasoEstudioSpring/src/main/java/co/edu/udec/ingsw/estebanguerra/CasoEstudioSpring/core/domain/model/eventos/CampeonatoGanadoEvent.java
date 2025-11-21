package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.eventos;

public class CampeonatoGanadoEvent extends DomainEvent {
    private final String equipoId;
    private final String nombreEquipo;

    public CampeonatoGanadoEvent(String equipoId, String nombreEquipo) {
        super();
        this.equipoId = equipoId;
        this.nombreEquipo = nombreEquipo;
    }

    public String getEquipoId() { return equipoId; }
    public String getNombreEquipo() { return nombreEquipo; }

    @Override
    public String getEventType() { return "CampeonatoGanado"; }
}