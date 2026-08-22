package co.edu.cesde.aplication;

import co.edu.cesde.config.Producto;

import java.util.List;

public interface iProductosService {
    void registrarProducto(Producto producto);
    List<Producto> listarProductos();
    Producto getProducto(int idProducto);
}