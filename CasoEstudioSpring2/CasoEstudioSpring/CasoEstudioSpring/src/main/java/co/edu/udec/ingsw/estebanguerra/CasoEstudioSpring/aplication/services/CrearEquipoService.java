package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.CrearEquipoCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper.EquipoMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.exceptions.EquipoYaExisteException;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.EquipoFutbol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.CrearEquipoUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.EquipoFutbolRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@Transactional
public class CrearEquipoService implements CrearEquipoUseCase {

    private final EquipoFutbolRepositoryPort equipoRepository;
    private final EquipoMapper equipoMapper;

    public CrearEquipoService(EquipoFutbolRepositoryPort equipoRepository,
                              EquipoMapper equipoMapper) {
        this.equipoRepository = equipoRepository;
        this.equipoMapper = equipoMapper;
    }

    @Override
    public EquipoResponse ejecutar(CrearEquipoCommand command) {

        if (equipoRepository.existePorNombre(command.getNombre())) {
            throw new EquipoYaExisteException(command.getNombre());
        }


        EquipoFutbol equipo = EquipoFutbol.crear(
                UUID.randomUUID().toString(),
                command.getNombre(),
                command.getEslogan(),
                command.getTecnico(),
                command.getPais(),
                command.getCiudad(),
                command.getCategoria()
        );


        EquipoFutbol equipoGuardado = equipoRepository.guardar(equipo);


        equipoGuardado.obtenerEventos().forEach(evento -> {
        });
        equipoGuardado.limpiarEventos();

        return equipoMapper.toResponse(equipoGuardado);
    }
}