package co.edu.udec.ingsw.estebanguerra.CasoEstudioSpring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CasoEstudioSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(CasoEstudioSpringApplication.class, args);
        System.out.println("""
            
            ========================================
            🚀 Aplicación iniciada correctamente
            ========================================
            📖 Interfaz Grafica: http://localhost:8080/frontend/index.html
            🗄️  H2 Console: http://localhost:8080/h2-console
            ========================================
            Credenciales de prueba:
            👤 Admin: admin / admin123
            👤 Entrenador: entrenador / entrenador123
            ========================================
            """);
    }
}

