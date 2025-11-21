package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.services;


import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper.EquipoMapper;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.BuscarEquipoUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.out.EquipoFutbolRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class BuscarEquipoService implements BuscarEquipoUseCase {

    private final EquipoFutbolRepositoryPort equipoRepository;
    private final EquipoMapper equipoMapper;

    public BuscarEquipoService(EquipoFutbolRepositoryPort equipoRepository,
                               EquipoMapper equipoMapper) {
        this.equipoRepository = equipoRepository;
        this.equipoMapper = equipoMapper;
    }

    @Override
    public Optional<EquipoResponse> buscarPorId(String id) {
        return equipoRepository.buscarPorId(id)
                .map(equipoMapper::toResponse);
    }

    @Override
    public List<EquipoResponse> buscarTodos() {
        return equipoRepository.buscarTodos().stream()
                .map(equipoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EquipoResponse> buscarPorPais(String pais) {
        return equipoRepository.buscarPorPais(pais).stream()
                .map(equipoMapper::toResponse)
                .collect(Collectors.toList());
    }
}

