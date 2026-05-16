package co.edu.cesde.Exceptions;

public class ClienteNoEncontradoException extends RuntimeException {

        public ClienteNoEncontradoException(int id) {
            super("Cliente no encontrado con id: " + id);
        }
    }

