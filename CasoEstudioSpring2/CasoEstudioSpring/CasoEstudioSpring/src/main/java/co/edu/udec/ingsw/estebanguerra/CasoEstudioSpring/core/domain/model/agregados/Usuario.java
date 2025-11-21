package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.constants.DomainConstants;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Nombre;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Rol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.eventos.*;
import java.util.List;
import java.util.Collections;
import java.util.Objects;
import java.util.ArrayList;

public class Usuario {
    private final String id;
    private String clave;
    private Nombre nombre;
    private final Rol rol;
    private final List<DomainEvent> domainEvents;

    private Usuario(String id, String clave, Nombre nombre, Rol rol) {
        this.id = Objects.requireNonNull(id, "El ID no puede ser null");
        this.clave = Objects.requireNonNull(clave, "La clave no puede ser null");
        this.nombre = Objects.requireNonNull(nombre, "El nombre no puede ser null");
        this.rol = Objects.requireNonNull(rol, "El rol no puede ser null");
        this.domainEvents = new ArrayList<>();
    }

    public static Usuario crear(String id, String clave, String nombre, Rol rol) {
        if (clave.length() < DomainConstants.MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                    "La clave debe tener al menos " + DomainConstants.MIN_PASSWORD_LENGTH + " caracteres"
            );
        }

        Usuario usuario = new Usuario(id, clave, new Nombre(nombre), rol);
        usuario.registrarEvento(new UsuarioCreadoEvent(id, nombre, rol.getValue()));
        return usuario;
    }

    public void cambiarClave(String nuevaClave) {
        if (nuevaClave == null || nuevaClave.length() < DomainConstants.MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException(
                    "La clave debe tener al menos " + DomainConstants.MIN_PASSWORD_LENGTH + " caracteres"
            );
        }
        this.clave = nuevaClave;
    }

    public void cambiarNombre(String nuevoNombre) {
        this.nombre = new Nombre(nuevoNombre);
    }

    public boolean tieneRol(Rol rol) {
        return this.rol == rol;
    }

    public boolean esAdmin() {
        return this.rol == Rol.ADMIN;
    }

    private void registrarEvento(DomainEvent event) {
        this.domainEvents.add(event);
    }

    public List<DomainEvent> obtenerEventos() {
        return Collections.unmodifiableList(domainEvents);
    }

    public void limpiarEventos() {
        this.domainEvents.clear();
    }

    public String getId() { return id; }
    public String getClave() { return clave; }
    public String getNombre() { return nombre.getValue(); }
    public Rol getRol() { return rol; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
