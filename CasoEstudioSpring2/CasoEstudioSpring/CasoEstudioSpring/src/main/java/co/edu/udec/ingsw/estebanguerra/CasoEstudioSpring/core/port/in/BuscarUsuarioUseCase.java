package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.UsuarioResponse;

import java.util.List;
import java.util.Optional;

public interface BuscarUsuarioUseCase {
    Optional<UsuarioResponse> buscarPorId(String id);
    List<UsuarioResponse> buscarTodos();
}
