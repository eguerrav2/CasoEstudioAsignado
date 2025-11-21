package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;

import java.util.List;
import java.util.Optional;

public interface BuscarEquipoUseCase {
    Optional<EquipoResponse> buscarPorId(String id);
    List<EquipoResponse> buscarTodos();
    List<EquipoResponse> buscarPorPais(String pais);
}
