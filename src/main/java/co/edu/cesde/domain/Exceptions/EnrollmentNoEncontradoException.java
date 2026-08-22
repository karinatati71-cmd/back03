package co.edu.cesde.domain.Exceptions;


public class EnrollmentNoEncontradoException extends RuntimeException {

        public EnrollmentNoEncontradoException(int id) {
            super("Producto no encontrado con id: " + id);
        }
    }


