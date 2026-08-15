package co.edu.cesde.app.services.impl;

import co.edu.cesde.app.services.iProductosService;
import co.edu.cesde.config.Producto;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class ProductosServiceImpl implements iProductosService {
    public ProductosServiceImpl(AlmacenVentas almacenVentas) {
    }

    @Override
    public void registrarProducto(Producto producto) {
        // implementación
    }



    @Override
    public List<Producto> listarProductos() {
        // implementación
        return new ArrayList<>();
    }

    @Override
    public Producto getProducto(int idProducto) {
        // implementación
        return null;
    }
}