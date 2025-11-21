package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.UsuarioResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper.UsuarioMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.BuscarUsuarioUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.UsuarioRepositoryPort;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class BuscarUsuarioService implements BuscarUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    public BuscarUsuarioService(UsuarioRepositoryPort usuarioRepository,
                                UsuarioMapper usuarioMapper) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
    }

    @Override
    public Optional<UsuarioResponse> buscarPorId(String id) {
        return usuarioRepository.buscarPorId(id)
                .map(usuarioMapper::toResponse);
    }

    @Override
    public List<UsuarioResponse> buscarTodos() {
        return usuarioRepository.buscarTodos().stream()
                .map(usuarioMapper::toResponse)
                .collect(Collectors.toList());
    }
}