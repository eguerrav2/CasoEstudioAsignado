package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CambiarClaveCommand {
    @NotBlank(message = "La clave anterior es obligatoria")
    private String claveAnterior;

    @NotBlank(message = "La nueva clave es obligatoria")
    @Size(min = 8, message = "La nueva clave debe tener al menos 8 caracteres")
    private String nuevaClave;

    public CambiarClaveCommand() {}

    public String getClaveAnterior() { return claveAnterior; }
    public void setClaveAnterior(String claveAnterior) { this.claveAnterior = claveAnterior; }
    public String getNuevaClave() { return nuevaClave; }
    public void setNuevaClave(String nuevaClave) { this.nuevaClave = nuevaClave; }
}