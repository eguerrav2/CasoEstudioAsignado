package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.eventos;

public class UsuarioCreadoEvent extends DomainEvent {
    private final String usuarioId;
    private final String nombre;
    private final String rol;

    public UsuarioCreadoEvent(String usuarioId, String nombre, String rol) {
        super();
        this.usuarioId = usuarioId;
        this.nombre = nombre;
        this.rol = rol;
    }

    public String getUsuarioId() { return usuarioId; }
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }

    @Override
    public String getEventType() { return "UsuarioCreado"; }
}