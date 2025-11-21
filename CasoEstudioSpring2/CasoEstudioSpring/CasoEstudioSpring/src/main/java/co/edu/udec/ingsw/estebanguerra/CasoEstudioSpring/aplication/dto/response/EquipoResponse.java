package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response;

public class EquipoResponse {
    private String id;
    private String nombre;
    private String eslogan;
    private String tecnico;
    private String pais;
    private String ciudad;
    private String categoria;
    private EstadisticasResponse estadisticas;

    public EquipoResponse() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getEslogan() { return eslogan; }
    public void setEslogan(String eslogan) { this.eslogan = eslogan; }
    public String getTecnico() { return tecnico; }
    public void setTecnico(String tecnico) { this.tecnico = tecnico; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public EstadisticasResponse getEstadisticas() { return estadisticas; }
    public void setEstadisticas(EstadisticasResponse estadisticas) { this.estadisticas = estadisticas; }
}