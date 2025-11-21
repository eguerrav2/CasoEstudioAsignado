package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions.EquipoNoEncontradoException;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.EliminarEquipoUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.EquipoFutbolRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EliminarEquipoService implements EliminarEquipoUseCase {

    private final EquipoFutbolRepositoryPort equipoRepository;

    public EliminarEquipoService(EquipoFutbolRepositoryPort equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    @Override
    public void ejecutar(String id) {
        if (!equipoRepository.existePorId(id)) {
            throw new EquipoNoEncontradoException(id);
        }
        equipoRepository.eliminar(id);
    }
}