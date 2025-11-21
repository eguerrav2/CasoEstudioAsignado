package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.request.LoginRequest;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.AuthResponse;

public interface LoginUseCase {
    AuthResponse ejecutar(LoginRequest request);
}
