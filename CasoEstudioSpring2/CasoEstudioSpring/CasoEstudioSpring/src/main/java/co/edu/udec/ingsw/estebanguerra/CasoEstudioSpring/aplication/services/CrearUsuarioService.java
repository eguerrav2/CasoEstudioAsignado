package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.CrearUsuarioCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.UsuarioResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper.UsuarioMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions.UsuarioYaExisteException;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.Usuario;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Rol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.CrearUsuarioUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.PasswordEncoderPort;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.UsuarioRepositoryPort;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Transactional
public class CrearUsuarioService implements CrearUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepository;
    private final PasswordEncoderPort passwordEncoder;
    private final UsuarioMapper usuarioMapper;

    public CrearUsuarioService(UsuarioRepositoryPort usuarioRepository,
                               PasswordEncoderPort passwordEncoder,
                               UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public UsuarioResponse ejecutar(CrearUsuarioCommand command) {
        if (usuarioRepository.buscarPorNombre(command.getNombre()).isPresent()) {
            throw new UsuarioYaExisteException(command.getNombre());
        }

        String claveEncriptada = passwordEncoder.encode(command.getClave());

        Usuario usuario = Usuario.crear(
                UUID.randomUUID().toString(),
                claveEncriptada,
                command.getNombre(),
                Rol.fromString(command.getRol())
        );

        Usuario usuarioGuardado = usuarioRepository.guardar(usuario);

        usuarioGuardado.obtenerEventos().forEach(evento -> {
        });
        usuarioGuardado.limpiarEventos();

        return usuarioMapper.toResponse(usuarioGuardado);
    }
}