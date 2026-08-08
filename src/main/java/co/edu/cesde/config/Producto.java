package co.edu.cesde.config;

import java.math.BigDecimal;

public class Producto {

    private final int idProducto;
    private final String nombreProducto;
    private final BigDecimal precioProducto;
    private int stock;

    private static int autoGeneradorId = 1;

    public Producto(String nombreProducto, BigDecimal precioProducto, int stock) {
        this.idProducto = autoGeneradorId++;
        this.nombreProducto = nombreProducto;
        this.precioProducto = precioProducto;
        this.stock = stock;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public BigDecimal getPrecioProducto() {
        return precioProducto;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public int getStock() {
        return stock;
    }

    public void descontarStock(int cantidad) {
        this.stock -= cantidad;
    }

    @Override
    public String toString() {

        return "Producto{" +
                "id= " + idProducto +
                ", nombre='" + nombreProducto + '\'' +
                ", precio=" + precioProducto +
                ", cantidad=" + stock +
                '}';
    }

}
