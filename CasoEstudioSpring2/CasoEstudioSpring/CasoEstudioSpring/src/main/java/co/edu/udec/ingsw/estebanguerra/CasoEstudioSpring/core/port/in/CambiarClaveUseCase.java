package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.CambiarClaveCommand;

public interface CambiarClaveUseCase {
    void ejecutar(String id, CambiarClaveCommand command);

}
