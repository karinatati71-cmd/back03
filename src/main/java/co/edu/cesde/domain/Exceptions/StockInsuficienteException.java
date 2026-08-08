package co.edu.cesde.domain.Exceptions;



    public class StockInsuficienteException extends RuntimeException {

        public StockInsuficienteException(int disponible) {
            super("Stock insuficiente. Disponible: " + disponible);
        }
    }

