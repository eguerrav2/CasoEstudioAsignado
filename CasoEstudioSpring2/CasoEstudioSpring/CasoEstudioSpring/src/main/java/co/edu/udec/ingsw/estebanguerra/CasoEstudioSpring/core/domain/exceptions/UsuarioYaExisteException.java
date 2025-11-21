package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions;

public class UsuarioYaExisteException extends DomainException {
    public UsuarioYaExisteException(String identificador) {
        super("Ya existe un usuario con el identificador: " + identificador);
    }
}