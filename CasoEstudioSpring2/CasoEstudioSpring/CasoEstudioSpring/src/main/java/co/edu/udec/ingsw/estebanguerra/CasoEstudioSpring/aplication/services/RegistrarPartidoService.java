package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.RegistrarPartidoCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper.EquipoMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions.EquipoNoEncontradoException;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.EquipoFutbol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.RegistrarPartidoUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.EquipoFutbolRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RegistrarPartidoService implements RegistrarPartidoUseCase {

    private final EquipoFutbolRepositoryPort equipoRepository;
    private final EquipoMapper equipoMapper;

    public RegistrarPartidoService(EquipoFutbolRepositoryPort equipoRepository,
                                   EquipoMapper equipoMapper) {
        this.equipoRepository = equipoRepository;
        this.equipoMapper = equipoMapper;
    }

    @Override
    public EquipoResponse ejecutar(String equipoId, RegistrarPartidoCommand command) {
        EquipoFutbol equipo = equipoRepository.buscarPorId(equipoId)
                .orElseThrow(() -> new EquipoNoEncontradoException(equipoId));

        equipo.registrarResultadoPartido(command.getResultado(), command.getGoles());

        EquipoFutbol equipoActualizado = equipoRepository.guardar(equipo);

        equipoActualizado.obtenerEventos().forEach(evento -> {
        });
        equipoActualizado.limpiarEventos();

        return equipoMapper.toResponse(equipoActualizado);
    }
}
