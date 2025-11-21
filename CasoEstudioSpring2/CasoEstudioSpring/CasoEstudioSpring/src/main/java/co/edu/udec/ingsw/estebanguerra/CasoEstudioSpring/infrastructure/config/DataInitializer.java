package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.infrastructure.config;

import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.CrearEquipoCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.aplication.dto.command.CrearUsuarioCommand;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.CrearEquipoUseCase;
import co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring.core.port.in.CrearUsuarioUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("!test") // No ejecutar en tests
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    CommandLineRunner initDatabase(CrearUsuarioUseCase crearUsuarioUseCase,
                                   CrearEquipoUseCase crearEquipoUseCase) {
        return args -> {
            log.info("Inicializando datos de prueba...");

            try {
                // Crear usuario admin
                CrearUsuarioCommand adminCommand = new CrearUsuarioCommand();
                adminCommand.setNombre("admin");
                adminCommand.setClave("admin123");
                adminCommand.setRol("ADMIN");
                crearUsuarioUseCase.ejecutar(adminCommand);
                log.info("✓ Usuario admin creado");

                // Crear usuario entrenador
                CrearUsuarioCommand entrenadorCommand = new CrearUsuarioCommand();
                entrenadorCommand.setNombre("entrenador");
                entrenadorCommand.setClave("entrenador123");
                entrenadorCommand.setRol("ENTRENADOR");
                crearUsuarioUseCase.ejecutar(entrenadorCommand);
                log.info("✓ Usuario entrenador creado");

                // Crear equipos de ejemplo
                CrearEquipoCommand realMadrid = new CrearEquipoCommand();
                realMadrid.setNombre("Real Madrid");
                realMadrid.setEslogan("Hala Madrid");
                realMadrid.setTecnico("Carlo Ancelotti");
                realMadrid.setPais("España");
                realMadrid.setCiudad("Madrid");
                realMadrid.setCategoria("Primera División");
                crearEquipoUseCase.ejecutar(realMadrid);
                log.info("✓ Equipo Real Madrid creado");

                CrearEquipoCommand barcelona = new CrearEquipoCommand();
                barcelona.setNombre("FC Barcelona");
                barcelona.setEslogan("Més que un club");
                barcelona.setTecnico("Xavi Hernández");
                barcelona.setPais("España");
                barcelona.setCiudad("Barcelona");
                barcelona.setCategoria("Primera División");
                crearEquipoUseCase.ejecutar(barcelona);
                log.info("✓ Equipo Barcelona creado");

                CrearEquipoCommand junior = new CrearEquipoCommand();
                junior.setNombre("Junior de Barranquilla");
                junior.setEslogan("El Tiburón");
                junior.setTecnico("Arturo Reyes");
                junior.setPais("Colombia");
                junior.setCiudad("Barranquilla");
                junior.setCategoria("Liga Betplay");
                crearEquipoUseCase.ejecutar(junior);
                log.info("✓ Equipo Junior creado");

                log.info("✅ Datos de prueba inicializados correctamente");
                log.info("📌 Credenciales de prueba:");
                log.info("   Admin - Usuario: admin, Clave: admin123");
                log.info("   Entrenador - Usuario: entrenador, Clave: entrenador123");

            } catch (Exception e) {
                log.error("Error inicializando datos de prueba", e);
            }
        };
    }
}
