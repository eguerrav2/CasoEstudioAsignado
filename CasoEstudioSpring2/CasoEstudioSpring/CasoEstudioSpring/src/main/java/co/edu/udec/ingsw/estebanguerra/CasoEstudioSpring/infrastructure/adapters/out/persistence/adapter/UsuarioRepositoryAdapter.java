package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.adapter;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.Usuario;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.UsuarioRepositoryPort;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.entity.UsuarioEntity;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.mapper.UsuarioPersistenceMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.repository.UsuarioJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class UsuarioRepositoryAdapter implements UsuarioRepositoryPort {

    private final UsuarioJpaRepository jpaRepository;
    private final UsuarioPersistenceMapper mapper;

    public UsuarioRepositoryAdapter(UsuarioJpaRepository jpaRepository,
                                    UsuarioPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        UsuarioEntity entity = mapper.toEntity(usuario);
        UsuarioEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Usuario> buscarPorId(String id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Usuario> buscarTodos() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void eliminar(String id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existePorId(String id) {
        return jpaRepository.existsById(id);
    }

    @Override
    public Optional<Usuario> buscarPorNombre(String nombre) {
        return jpaRepository.findByNombre(nombre)
                .map(mapper::toDomain);
    }
}