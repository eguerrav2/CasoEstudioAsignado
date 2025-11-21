package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper.EquipoMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions.EquipoNoEncontradoException;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.EquipoFutbol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.CambiarTecnicoUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.EquipoFutbolRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CambiarTecnicoService implements CambiarTecnicoUseCase {

    private final EquipoFutbolRepositoryPort equipoRepository;
    private final EquipoMapper equipoMapper;

    public CambiarTecnicoService(EquipoFutbolRepositoryPort equipoRepository,
                                 EquipoMapper equipoMapper) {
        this.equipoRepository = equipoRepository;
        this.equipoMapper = equipoMapper;
    }

    @Override
    public EquipoResponse ejecutar(String equipoId, String nuevoTecnico) {
        EquipoFutbol equipo = equipoRepository.buscarPorId(equipoId)
                .orElseThrow(() -> new EquipoNoEncontradoException(equipoId));

        equipo.cambiarTecnico(nuevoTecnico);

        EquipoFutbol equipoActualizado = equipoRepository.guardar(equipo);
        equipoActualizado.limpiarEventos();

        return equipoMapper.toResponse(equipoActualizado);
    }
}