package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.EquipoFutbol;
import java.util.List;
import java.util.Optional;

public interface EquipoFutbolRepositoryPort {
    EquipoFutbol guardar(EquipoFutbol equipo);
    Optional<EquipoFutbol> buscarPorId(String id);
    List<EquipoFutbol> buscarTodos();
    List<EquipoFutbol> buscarPorPais(String pais);
    void eliminar(String id);
    boolean existePorId(String id);
    boolean existePorNombre(String nombre);
}
