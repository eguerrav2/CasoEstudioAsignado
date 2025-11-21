package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.eventos;

public class EquipoCreadoEvent extends DomainEvent {
    private final String equipoId;
    private final String nombre;

    public EquipoCreadoEvent(String equipoId, String nombre) {
        super();
        this.equipoId = equipoId;
        this.nombre = nombre;
    }

    public String getEquipoId() { return equipoId; }
    public String getNombre() { return nombre; }

    @Override
    public String getEventType() { return "EquipoCreado"; }
}
