package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.adapter;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.EquipoFutbol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Estadisticas;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.EquipoFutbolRepositoryPort;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.entity.EquipoFutbolEntity;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.mapper.EquipoFutbolPersistenceMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.repository.EquipoFutbolJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class EquipoFutbolRepositoryAdapter implements EquipoFutbolRepositoryPort {

    private final EquipoFutbolJpaRepository jpaRepository;
    private final EquipoFutbolPersistenceMapper mapper;

    public EquipoFutbolRepositoryAdapter(EquipoFutbolJpaRepository jpaRepository,
                                         EquipoFutbolPersistenceMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public EquipoFutbol guardar(EquipoFutbol equipo) {
        System.out.println("🔸 RepositoryAdapter - Guardando equipo: " + equipo.getId());
        System.out.println("🔸 Estadísticas: PJ=" + equipo.getEstadisticas().getNumPartidosJugados());

        Optional<EquipoFutbolEntity> existingEntity = jpaRepository.findById(equipo.getId());

        EquipoFutbolEntity entity;
        if (existingEntity.isPresent()) {
            System.out.println("🔸 Actualizando equipo existente");
            entity = existingEntity.get();
            mapper.updateEntityFromDomain(entity, equipo);
        } else {
            System.out.println("🔸 Creando nuevo equipo");
            entity = mapper.toEntity(equipo);
        }

        EquipoFutbolEntity savedEntity = jpaRepository.save(entity);
        System.out.println("🔸 Entity guardada - ID: " + savedEntity.getId());

        jpaRepository.flush();
        System.out.println("🔸 Flush ejecutado");

        Optional<EquipoFutbolEntity> verification = jpaRepository.findById(equipo.getId());
        if (verification.isPresent()) {
            System.out.println("✅ VERIFICADO: Equipo existe en BD con PJ=" + verification.get().getNumPartidosJugados());
        } else {
            System.err.println("❌ ERROR: Equipo NO existe en BD después de guardar!");
        }

        return equipo;
    }

    @Override
    public Optional<EquipoFutbol> buscarPorId(String id) {
        return jpaRepository.findById(id)
                .map(this::entityToDomain);  // ⬅️ USAR MÉTODO AUXILIAR
    }

    @Override
    public List<EquipoFutbol> buscarTodos() {
        return jpaRepository.findAll().stream()
                .map(this::entityToDomain)  // ⬅️ USAR MÉTODO AUXILIAR
                .collect(Collectors.toList());
    }

    @Override
    public List<EquipoFutbol> buscarPorPais(String pais) {
        return jpaRepository.findByPais(pais).stream()
                .map(this::entityToDomain)  // ⬅️ USAR MÉTODO AUXILIAR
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
    public boolean existePorNombre(String nombre) {
        return jpaRepository.existsByNombre(nombre);
    }

    private EquipoFutbol entityToDomain(EquipoFutbolEntity entity) {
        return mapper.toDomain(entity);
    }
}