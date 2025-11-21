package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.UsuarioResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getRol().getValue()
        );
    }
}