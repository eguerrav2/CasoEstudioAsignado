package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions;

public class EquipoNoEncontradoException extends DomainException {
    public EquipoNoEncontradoException(String id) {
        super("Equipo no encontrado con ID: " + id);
    }
}
