package co.edu.cesde.app.services;

import co.edu.cesde.config.Producto;
import co.edu.cesde.domain.Exceptions.Venta;

import java.math.BigDecimal;
import java.util.List;

public interface IVentasService {

    abstract boolean registrarVenta(Venta venta);
    List<Venta> listarVentas();
    int ventasPorProducto(int idProducto);
    BigDecimal totalVendido();
    Producto productoMasVendido();
}
