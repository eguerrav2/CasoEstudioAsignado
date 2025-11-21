package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.CrearUsuarioCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.UsuarioResponse;

public interface CrearUsuarioUseCase {
    UsuarioResponse ejecutar(CrearUsuarioCommand command);
}

