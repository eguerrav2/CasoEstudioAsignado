package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.constants.DomainConstants;
import java.util.Objects;

public class Nombre {
    private final String value;
    public Nombre(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (value.trim().length() < DomainConstants.MIN_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    "El nombre debe tener al menos " + DomainConstants.MIN_NAME_LENGTH + " caracteres"
            );
        }
        if (value.length() > DomainConstants.MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                    "El nombre no puede exceder " + DomainConstants.MAX_NAME_LENGTH + " caracteres"
            );
        }
        this.value = value.trim();
    }

    public String getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Nombre nombre = (Nombre) o;
        return Objects.equals(value, nombre.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}

