package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.ActualizarUsuarioCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.UsuarioResponse;

public interface ActualizarUsuarioUseCase {
    UsuarioResponse ejecutar(String id, ActualizarUsuarioCommand command);
}

