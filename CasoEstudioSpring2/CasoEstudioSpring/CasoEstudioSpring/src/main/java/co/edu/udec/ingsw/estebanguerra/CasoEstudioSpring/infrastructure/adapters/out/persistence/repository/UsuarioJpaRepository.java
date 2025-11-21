package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.repository;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, String> {
    Optional<UsuarioEntity> findByNombre(String nombre);
    boolean existsByNombre(String nombre);
}
