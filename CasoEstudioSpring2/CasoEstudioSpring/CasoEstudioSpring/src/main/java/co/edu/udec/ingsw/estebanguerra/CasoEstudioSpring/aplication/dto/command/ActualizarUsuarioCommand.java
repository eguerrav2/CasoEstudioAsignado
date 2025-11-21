package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command;

import jakarta.validation.constraints.Size;

public class ActualizarUsuarioCommand {
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String nombre;

    private String rol;

    public ActualizarUsuarioCommand() {}

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
