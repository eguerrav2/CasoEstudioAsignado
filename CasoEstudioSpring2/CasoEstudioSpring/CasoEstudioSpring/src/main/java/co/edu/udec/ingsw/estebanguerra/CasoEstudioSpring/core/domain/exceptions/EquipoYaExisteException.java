package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions;

public class EquipoYaExisteException extends DomainException {
    public EquipoYaExisteException(String nombre) {
        super("Ya existe un equipo con el nombre: " + nombre);
    }
}