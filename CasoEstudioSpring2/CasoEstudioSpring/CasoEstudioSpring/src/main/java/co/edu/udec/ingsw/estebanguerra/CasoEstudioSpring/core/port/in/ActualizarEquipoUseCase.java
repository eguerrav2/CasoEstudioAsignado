package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.ActualizarEquipoCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;

public interface ActualizarEquipoUseCase {
    EquipoResponse ejecutar(String id, ActualizarEquipoCommand command);
}
