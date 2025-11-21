package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Estadisticas;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Nombre;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Ubicacion;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.eventos.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Collections;

public class EquipoFutbol {
    private final String id;
    private Nombre nombre;
    private String eslogan;
    private String tecnico;
    private Ubicacion ubicacion;
    private String categoria;
    private Estadisticas estadisticas;
    private final List<DomainEvent> domainEvents;

    private EquipoFutbol(String id, Nombre nombre, String eslogan, String tecnico,
                         Ubicacion ubicacion, String categoria, Estadisticas estadisticas) {
        this.id = Objects.requireNonNull(id, "El ID no puede ser null");
        this.nombre = Objects.requireNonNull(nombre, "El nombre no puede ser null");
        this.eslogan = eslogan != null ? eslogan : "";
        this.tecnico = Objects.requireNonNull(tecnico, "El técnico no puede ser null");
        this.ubicacion = Objects.requireNonNull(ubicacion, "La ubicación no puede ser null");
        this.categoria = Objects.requireNonNull(categoria, "La categoría no puede ser null");
        this.estadisticas = estadisticas != null ? estadisticas : new Estadisticas();
        this.domainEvents = new ArrayList<>();
        validarInvariantes();
    }

    public static EquipoFutbol crear(String id, String nombre, String eslogan,
                                     String tecnico, String pais, String ciudad, String categoria) {
        EquipoFutbol equipo = new EquipoFutbol(
                id, new Nombre(nombre), eslogan, tecnico,
                new Ubicacion(pais, ciudad), categoria, new Estadisticas()
        );
        equipo.registrarEvento(new EquipoCreadoEvent(id, nombre));
        return equipo;
    }

    private void validarInvariantes() {
        if (tecnico == null || tecnico.trim().length() < 2) {
            throw new IllegalArgumentException("El técnico debe tener al menos 2 caracteres");
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            throw new IllegalArgumentException("La categoría es obligatoria");
        }
    }

    public void registrarResultadoPartido(String resultado, int goles) {
        if (!esResultadoValido(resultado)) {
            throw new IllegalArgumentException("Resultado no válido: " + resultado);
        }
        this.estadisticas = this.estadisticas.agregarPartido(resultado, goles);
        registrarEvento(new PartidoRegistradoEvent(this.id, resultado, goles));
    }

    private boolean esResultadoValido(String resultado) {
        return "GANADO".equals(resultado) || "EMPATE".equals(resultado) || "PERDIDO".equals(resultado);
    }

    public void ganarCampeonato() {
        this.estadisticas = this.estadisticas.agregarCampeonato();
        registrarEvento(new CampeonatoGanadoEvent(this.id, this.nombre.getValue()));
    }

    public void registrarExpulsion() {
        this.estadisticas = this.estadisticas.agregarExpulsion();
    }

    public void cambiarTecnico(String nuevoTecnico) {
        if (nuevoTecnico == null || nuevoTecnico.trim().length() < 2) {
            throw new IllegalArgumentException("El técnico debe tener al menos 2 caracteres");
        }
        this.tecnico = nuevoTecnico;
    }

    public void actualizarInformacion(String nombre, String eslogan, String ciudad, String categoria) {
        if (nombre != null) this.nombre = new Nombre(nombre);
        if (eslogan != null) this.eslogan = eslogan;
        if (ciudad != null) this.ubicacion = new Ubicacion(this.ubicacion.getPais(), ciudad);
        if (categoria != null) this.categoria = categoria;
        validarInvariantes();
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

    public static EquipoFutbol reconstruir(
            String id, String nombre, String eslogan, String tecnico,
            String pais, String ciudad, String categoria,
            Estadisticas estadisticas) {

        EquipoFutbol equipo = new EquipoFutbol(
                id,
                new Nombre(nombre),
                eslogan,
                tecnico,
                new Ubicacion(pais, ciudad),
                categoria,
                estadisticas  // Estadísticas bd
        );
        equipo.limpiarEventos();
        return equipo;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre.getValue(); }
    public String getEslogan() { return eslogan; }
    public String getTecnico() { return tecnico; }
    public String getPais() { return ubicacion.getPais(); }
    public String getCiudad() { return ubicacion.getCiudad(); }
    public String getCategoria() { return categoria; }
    public Estadisticas getEstadisticas() { return estadisticas; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EquipoFutbol that = (EquipoFutbol) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

