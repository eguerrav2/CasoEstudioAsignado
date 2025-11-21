package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.constants.DomainConstants;

public enum Rol {
    ADMIN(DomainConstants.ROL_ADMIN),
    ENTRENADOR(DomainConstants.ROL_ENTRENADOR),
    USUARIO(DomainConstants.ROL_USUARIO);

    private final String value;

    Rol(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Rol fromString(String text) {
        for (Rol rol : Rol.values()) {
            if (rol.value.equalsIgnoreCase(text)) {
                return rol;
            }
        }
        throw new IllegalArgumentException("Rol no válido: " + text);
    }
}




