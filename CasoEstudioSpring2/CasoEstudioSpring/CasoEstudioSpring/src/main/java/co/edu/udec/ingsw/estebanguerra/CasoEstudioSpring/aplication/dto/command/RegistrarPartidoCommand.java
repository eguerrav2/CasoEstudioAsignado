package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class RegistrarPartidoCommand {
    @NotBlank(message = "El resultado es obligatorio")
    @Pattern(regexp = "GANADO|EMPATE|PERDIDO", message = "Resultado debe ser GANADO, EMPATE o PERDIDO")
    private String resultado;

    @Min(value = 0, message = "Los goles no pueden ser negativos")
    private int goles;

    public RegistrarPartidoCommand() {}

    public String getResultado() { return resultado; }
    public void setResultado(String resultado) { this.resultado = resultado; }
    public int getGoles() { return goles; }
    public void setGoles(int goles) { this.goles = goles; }
}
