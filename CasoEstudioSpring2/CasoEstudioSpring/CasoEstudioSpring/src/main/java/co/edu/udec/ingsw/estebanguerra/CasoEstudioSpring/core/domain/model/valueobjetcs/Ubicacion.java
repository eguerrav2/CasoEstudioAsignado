package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.constants.DomainConstants;
import java.util.Objects;

public class Ubicacion {
    private final String pais;
    private final String ciudad;

    public Ubicacion(String pais, String ciudad) {
        if (pais == null || pais.trim().isEmpty()) {
            throw new IllegalArgumentException("El país no puede estar vacío");
        }
        if (ciudad == null || ciudad.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede estar vacía");
        }
        this.pais = pais.trim();
        this.ciudad = ciudad.trim();
    }

    public String getPais() {
        return pais;
    }

    public String getCiudad() {
        return ciudad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ubicacion ubicacion = (Ubicacion) o;
        return Objects.equals(pais, ubicacion.pais) &&
                Objects.equals(ciudad, ubicacion.ciudad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pais, ciudad);
    }

    @Override
    public String toString() {
        return ciudad + ", " + pais;
    }
}

