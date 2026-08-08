package co.edu.cesde.app.services;

import co.edu.cesde.app.services.SistemaVentas;
import co.edu.cesde.config.CreadorSistemaVentas;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication

public class Main {

    public static void main(String[] args) {
        SistemaVentas sistemaVentas = CreadorSistemaVentas.crear();
        sistemaVentas.run();
    }
}
