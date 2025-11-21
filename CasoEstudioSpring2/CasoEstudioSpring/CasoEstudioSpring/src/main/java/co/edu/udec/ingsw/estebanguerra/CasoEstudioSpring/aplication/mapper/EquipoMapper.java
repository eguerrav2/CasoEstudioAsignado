package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.mapper;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.EquipoFutbol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Estadisticas;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EstadisticasResponse;
import org.springframework.stereotype.Component;

@Component
public class EquipoMapper {

    public EquipoResponse toResponse(EquipoFutbol equipo) {
        EquipoResponse response = new EquipoResponse();
        response.setId(equipo.getId());
        response.setNombre(equipo.getNombre());
        response.setEslogan(equipo.getEslogan());
        response.setTecnico(equipo.getTecnico());
        response.setPais(equipo.getPais());
        response.setCiudad(equipo.getCiudad());
        response.setCategoria(equipo.getCategoria());
        response.setEstadisticas(toEstadisticasResponse(equipo.getEstadisticas()));
        return response;
    }

    private EstadisticasResponse toEstadisticasResponse(Estadisticas stats) {
        EstadisticasResponse response = new EstadisticasResponse();
        response.setNumGoles(stats.getNumGoles());
        response.setNumPartidosJugados(stats.getNumPartidosJugados());
        response.setNumPartidosGanados(stats.getNumPartidosGanados());
        response.setNumCampeonatos(stats.getNumCampeonatos());
        response.setNumExpulsiones(stats.getNumExpulsiones());
        response.setNumEmpates(stats.getNumEmpates());
        response.setNumPartidosPerdidos(stats.getNumPartidosPerdidos());
        return response;
    }
}