package co.edu.cesde.app.services.impl;

import co.edu.cesde.domain.Exceptions.ClienteNoEncontradoException;
import co.edu.cesde.domain.Exceptions.ProductoNoEncontradoException;
import co.edu.cesde.domain.Exceptions.StockInsuficienteException;
import co.edu.cesde.config.Cliente;
import co.edu.cesde.config.Producto;
import co.edu.cesde.domain.Exceptions.Venta;

import java.util.ArrayList;
import java.util.List;

public class AlmacenVentas {

    private final List<Producto> productos = new ArrayList<>();
    private final List<Cliente>getCliente  = new ArrayList<>();
    private final List<Venta> ventas = new ArrayList<>();
    private List<Cliente> cliente;


    public List<Producto> getProductos() {
        return productos;
    }

    public List<Cliente> getClientes() {
        return cliente;
    }

    public List<Venta> getVentas() {
        return ventas;
    }


    private void registrarVenta() {

        try {
            Cliente cliente = cliente.getCliente(idCliente);
            Producto producto = productos.getProducto(idProducto);
            int cantidadVendida = 0;
            ventas.registrarVenta(new Venta(cliente, producto, cantidadVendida));
            System.out.println("Venta registrada correctamente.");
        } catch (ClienteNoEncontradoException | ProductoNoEncontradoException | StockInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}


