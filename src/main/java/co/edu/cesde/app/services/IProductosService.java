package co.edu.cesde.app.services;

import co.edu.cesde.config.Producto;

import java.util.List;

public interface IProductosService {

    void registrarProducto(Producto producto);
    List<Producto> listarProductos();
    Producto getProducto(int idProducto);
}

