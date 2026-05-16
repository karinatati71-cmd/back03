package co.edu.cesde.Exceptions;



    public class StockInsuficienteException extends RuntimeException {

        public StockInsuficienteException(int disponible) {
            super("Stock insuficiente. Disponible: " + disponible);
        }
    }

