package co.edu.cesde.app.services.impl;

import co.edu.cesde.domain.Exceptions.ProductoNoEncontradoException;
import co.edu.cesde.config.Producto;
import co.edu.cesde.app.services.IProductosService;

import java.util.List;

public record ProductosServiceImpl(AlmacenVentas almacenVentas) implements IProductosService {

    @Override
    public void registrarProducto(Producto producto) {
        almacenVentas.getProductos().add(producto);
    }

    @Override
    public List<Producto> listarProductos() {
        return almacenVentas.getProductos();
    }

    @Override
    public Producto getProducto(int idProduct) {
        for (Producto producto : almacenVentas.getProductos()) {
            if (producto.getIdProducto() == idProduct) {
                return producto;
            }
        }
        return null;
    }

    @Override
    public Producto getProducto(int idProducto) {
        for (Producto producto : almacenVentas.getProductos()) {
            if (producto.getIdProducto() == idProducto) {
                return producto;
            }
        }
        throw new ProductoNoEncontradoException(idProducto);
    }
}

