package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.RegistrarPartidoCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;

public interface RegistrarPartidoUseCase {
    EquipoResponse ejecutar(String equipoId, RegistrarPartidoCommand command);
}
