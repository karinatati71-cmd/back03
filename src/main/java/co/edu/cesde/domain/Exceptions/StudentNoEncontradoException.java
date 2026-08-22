package co.edu.cesde.domain.Exceptions;

public class StudentNoEncontradoException extends RuntimeException {

        public StudentNoEncontradoException(int id) {
            super("Cliente no encontrado con id: " + id);
        }
    }

