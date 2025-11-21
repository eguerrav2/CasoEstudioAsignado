package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.mapper;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.Usuario;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Rol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.entity.UsuarioEntity;
import org.springframework.stereotype.Component;

@Component
public class UsuarioPersistenceMapper {

    public UsuarioEntity toEntity(Usuario usuario) {
        return new UsuarioEntity(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getClave(),
                usuario.getRol().getValue()
        );
    }

    public Usuario toDomain(UsuarioEntity entity) {
        return Usuario.crear(
                entity.getId(),
                entity.getClave(),
                entity.getNombre(),
                Rol.fromString(entity.getRol())
        );
    }
}