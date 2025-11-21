package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions.UsuarioNoEncontradoException;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.EliminarUsuarioUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.UsuarioRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EliminarUsuarioService implements EliminarUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepository;

    public EliminarUsuarioService(UsuarioRepositoryPort usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public void ejecutar(String id) {
        if (!usuarioRepository.existePorId(id)) {
            throw new UsuarioNoEncontradoException(id);
        }
        usuarioRepository.eliminar(id);
    }
}