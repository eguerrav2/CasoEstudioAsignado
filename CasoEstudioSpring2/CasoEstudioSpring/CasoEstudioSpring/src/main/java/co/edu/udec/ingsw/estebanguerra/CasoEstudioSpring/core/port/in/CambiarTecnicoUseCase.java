package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;

public interface CambiarTecnicoUseCase {
    EquipoResponse ejecutar(String equipoId, String nuevoTecnico);
}
