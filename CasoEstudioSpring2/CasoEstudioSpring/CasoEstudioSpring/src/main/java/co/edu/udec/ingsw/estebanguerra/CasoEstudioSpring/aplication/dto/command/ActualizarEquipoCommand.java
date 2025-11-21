package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command;

public class ActualizarEquipoCommand {
    private String nombre;
    private String eslogan;
    private String ciudad;
    private String categoria;

    public ActualizarEquipoCommand() {}

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEslogan() { return eslogan; }
    public void setEslogan(String eslogan) { this.eslogan = eslogan; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}

