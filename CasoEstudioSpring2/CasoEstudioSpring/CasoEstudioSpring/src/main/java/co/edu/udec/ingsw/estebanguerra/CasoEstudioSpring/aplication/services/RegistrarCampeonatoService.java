package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper.EquipoMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions.EquipoNoEncontradoException;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.EquipoFutbol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.RegistrarCampeonatoUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.EquipoFutbolRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RegistrarCampeonatoService implements RegistrarCampeonatoUseCase {

    private final EquipoFutbolRepositoryPort equipoRepository;
    private final EquipoMapper equipoMapper;

    public RegistrarCampeonatoService(EquipoFutbolRepositoryPort equipoRepository,
                                      EquipoMapper equipoMapper) {
        this.equipoRepository = equipoRepository;
        this.equipoMapper = equipoMapper;
    }

    @Override
    public EquipoResponse ejecutar(String equipoId) {
        EquipoFutbol equipo = equipoRepository.buscarPorId(equipoId)
                .orElseThrow(() -> new EquipoNoEncontradoException(equipoId));

        equipo.ganarCampeonato();

        EquipoFutbol equipoActualizado = equipoRepository.guardar(equipo);
        equipoActualizado.limpiarEventos();

        return equipoMapper.toResponse(equipoActualizado);
    }
}
