package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CambiarTecnicoCommand {

    @NotBlank(message = "El nombre del técnico es obligatorio")
    @Size(min = 2, message = "El nombre debe tener al menos 2 caracteres")
    private String nuevoTecnico;

    public CambiarTecnicoCommand() {}

    public String getNuevoTecnico() { return nuevoTecnico; }
    public void setNuevoTecnico(String nuevoTecnico) { this.nuevoTecnico = nuevoTecnico; }
}