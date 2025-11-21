package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.repository;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.entity.EquipoFutbolEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipoFutbolJpaRepository extends JpaRepository<EquipoFutbolEntity, String> {
    List<EquipoFutbolEntity> findByPais(String pais);
    boolean existsByNombre(String nombre);
}