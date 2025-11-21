package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.CambiarClaveCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions.UsuarioNoEncontradoException;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.Usuario;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.CambiarClaveUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.PasswordEncoderPort;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.UsuarioRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CambiarClaveService implements CambiarClaveUseCase {

    private final UsuarioRepositoryPort usuarioRepository;
    private final PasswordEncoderPort passwordEncoder;

    public CambiarClaveService(UsuarioRepositoryPort usuarioRepository,
                               PasswordEncoderPort passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void ejecutar(String id, CambiarClaveCommand command) {
        Usuario usuario = usuarioRepository.buscarPorId(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException(id));

        if (!passwordEncoder.matches(command.getClaveAnterior(), usuario.getClave())) {
            throw new IllegalArgumentException("La clave anterior no es correcta");
        }

        String nuevaClaveEncriptada = passwordEncoder.encode(command.getNuevaClave());
        usuario.cambiarClave(nuevaClaveEncriptada);

        usuarioRepository.guardar(usuario);
    }
}