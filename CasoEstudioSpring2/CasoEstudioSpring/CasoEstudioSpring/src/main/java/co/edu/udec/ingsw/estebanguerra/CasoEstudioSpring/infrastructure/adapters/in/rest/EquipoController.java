package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.adapters.in.rest;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.CrearEquipoCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.RegistrarPartidoCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.response.EquipoResponse;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/equipos")
@Tag(name = "Equipos", description = "Gestión de equipos de fútbol")
public class EquipoController {

    private final CrearEquipoUseCase crearEquipoUseCase;
    private final BuscarEquipoUseCase buscarEquipoUseCase;
    private final EliminarEquipoUseCase eliminarEquipoUseCase;
    private final RegistrarPartidoUseCase registrarPartidoUseCase;
    private final RegistrarCampeonatoUseCase registrarCampeonatoUseCase;

    public EquipoController(CrearEquipoUseCase crearEquipoUseCase,
                            BuscarEquipoUseCase buscarEquipoUseCase,
                            EliminarEquipoUseCase eliminarEquipoUseCase,
                            RegistrarPartidoUseCase registrarPartidoUseCase,
                            RegistrarCampeonatoUseCase registrarCampeonatoUseCase) {
        this.crearEquipoUseCase = crearEquipoUseCase;
        this.buscarEquipoUseCase = buscarEquipoUseCase;
        this.eliminarEquipoUseCase = eliminarEquipoUseCase;
        this.registrarPartidoUseCase = registrarPartidoUseCase;
        this.registrarCampeonatoUseCase = registrarCampeonatoUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear nuevo equipo")
    public ResponseEntity<EquipoResponse> crear(@Valid @RequestBody CrearEquipoCommand command) {
        System.out.println("========================================");
        System.out.println("📥 CREAR EQUIPO - Request recibido");
        System.out.println("Nombre: " + command.getNombre());
        System.out.println("Técnico: " + command.getTecnico());
        System.out.println("País: " + command.getPais());
        System.out.println("========================================");

        try {
            EquipoResponse response = crearEquipoUseCase.ejecutar(command);
            System.out.println("✅ Equipo creado exitosamente: " + response.getId());
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            System.err.println("❌ Error al crear equipo: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar equipo por ID")
    public ResponseEntity<EquipoResponse> buscarPorId(@PathVariable String id) {
        return buscarEquipoUseCase.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Listar todos los equipos")
    public ResponseEntity<List<EquipoResponse>> listarTodos() {
        List<EquipoResponse> equipos = buscarEquipoUseCase.buscarTodos();
        return ResponseEntity.ok(equipos);
    }

    @GetMapping("/pais/{pais}")
    @Operation(summary = "Buscar equipos por país")
    public ResponseEntity<List<EquipoResponse>> buscarPorPais(@PathVariable String pais) {
        List<EquipoResponse> equipos = buscarEquipoUseCase.buscarPorPais(pais);
        return ResponseEntity.ok(equipos);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar equipo")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        eliminarEquipoUseCase.ejecutar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/partidos")
    @Operation(summary = "Registrar resultado de partido")
    public ResponseEntity<EquipoResponse> registrarPartido(
            @PathVariable String id,
            @Valid @RequestBody RegistrarPartidoCommand command) {
        System.out.println("========================================");
        System.out.println("📥 REGISTRAR PARTIDO - Request recibido");
        System.out.println("Equipo ID: " + id);
        System.out.println("Resultado: " + command.getResultado());
        System.out.println("Goles: " + command.getGoles());
        System.out.println("========================================");

        try {
            EquipoResponse response = registrarPartidoUseCase.ejecutar(id, command);
            System.out.println("✅ Partido registrado exitosamente");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.err.println("❌ Error al registrar partido: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @PostMapping("/{id}/campeonatos")
    @Operation(summary = "Registrar campeonato ganado")
    public ResponseEntity<EquipoResponse> registrarCampeonato(@PathVariable String id) {
        EquipoResponse response = registrarCampeonatoUseCase.ejecutar(id);
        return ResponseEntity.ok(response);
    }
}

