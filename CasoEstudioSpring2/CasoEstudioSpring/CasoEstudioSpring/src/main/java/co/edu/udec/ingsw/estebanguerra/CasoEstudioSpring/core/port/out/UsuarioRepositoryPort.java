package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.Usuario;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepositoryPort {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> buscarPorId(String id);
    List<Usuario> buscarTodos();
    void eliminar(String id);
    boolean existePorId(String id);
    Optional<Usuario> buscarPorNombre(String nombre);
}
