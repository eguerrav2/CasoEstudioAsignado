package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out;

public interface PasswordEncoderPort {
    String encode(String rawPassword);
    boolean matches(String rawPassword, String encodedPassword);
}
