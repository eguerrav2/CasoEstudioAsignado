package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions;

public class UsuarioNoEncontradoException extends DomainException {
    public UsuarioNoEncontradoException(String id) {
        super("Usuario no encontrado con ID: " + id);
    }
}