package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.constants;

public class DomainConstants {

    //Roles de usuario
    public static final String ROL_ADMIN = "ADMIN";
    public static final String ROL_USUARIO = "USUARIO";
    public static final String ROL_ENTRENADOR =  "ENTRENADOR";

    //Validaciones
    public static final int MIN_PASSWORD_LENGTH = 8;
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 50;

    //Resultados partidos
    public static final String RESULTADO_GANADO = "GANADO";
    public static final String RESULTADO_EMPATE = "EMPATE";
    public static final String RESULTADO_PERDIDO = "PERDIDO";

    private DomainConstants() {
        throw new IllegalStateException("Clase de constantes");
    }
}
