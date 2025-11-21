package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.mapper;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.agregados.EquipoFutbol;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.domain.model.valueobjetcs.Estadisticas;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.out.persistence.entity.EquipoFutbolEntity;
import org.springframework.stereotype.Component;

@Component
public class EquipoFutbolPersistenceMapper {

    public EquipoFutbolEntity toEntity(EquipoFutbol equipo) {
        EquipoFutbolEntity entity = new EquipoFutbolEntity();
        entity.setId(equipo.getId());
        entity.setNombre(equipo.getNombre());
        entity.setEslogan(equipo.getEslogan());
        entity.setTecnico(equipo.getTecnico());
        entity.setPais(equipo.getPais());
        entity.setCiudad(equipo.getCiudad());
        entity.setCategoria(equipo.getCategoria());

        Estadisticas stats = equipo.getEstadisticas();
        entity.setNumGoles(stats.getNumGoles());
        entity.setNumPartidosJugados(stats.getNumPartidosJugados());
        entity.setNumPartidosGanados(stats.getNumPartidosGanados());
        entity.setNumCampeonatos(stats.getNumCampeonatos());
        entity.setNumExpulsiones(stats.getNumExpulsiones());
        entity.setNumEmpates(stats.getNumEmpates());

        return entity;
    }

    public EquipoFutbol toDomain(EquipoFutbolEntity entity) {
        // Reconstruir estadísticas desde la BD
        Estadisticas estadisticas = new Estadisticas(
                entity.getNumGoles(),
                entity.getNumPartidosJugados(),
                entity.getNumPartidosGanados(),
                entity.getNumCampeonatos(),
                entity.getNumExpulsiones(),
                entity.getNumEmpates()
        );

        // Usar el metodo factory especial para reconstruir
        return EquipoFutbol.reconstruir(
                entity.getId(),
                entity.getNombre(),
                entity.getEslogan(),
                entity.getTecnico(),
                entity.getPais(),
                entity.getCiudad(),
                entity.getCategoria(),
                estadisticas  
        );
    }

    public void updateEntityFromDomain(EquipoFutbolEntity entity, EquipoFutbol equipo) {
        entity.setNombre(equipo.getNombre());
        entity.setEslogan(equipo.getEslogan());
        entity.setTecnico(equipo.getTecnico());
        entity.setCiudad(equipo.getCiudad());
        entity.setCategoria(equipo.getCategoria());

        Estadisticas stats = equipo.getEstadisticas();
        entity.setNumGoles(stats.getNumGoles());
        entity.setNumPartidosJugados(stats.getNumPartidosJugados());
        entity.setNumPartidosGanados(stats.getNumPartidosGanados());
        entity.setNumCampeonatos(stats.getNumCampeonatos());
        entity.setNumExpulsiones(stats.getNumExpulsiones());
        entity.setNumEmpates(stats.getNumEmpates());
    }
}