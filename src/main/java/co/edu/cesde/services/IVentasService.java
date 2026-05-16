package co.edu.cesde.services;

import co.edu.cesde.models.Producto;
import co.edu.cesde.models.Venta;

import java.math.BigDecimal;
import java.util.List;

public interface IVentasService {

    abstract void registrarVenta(Venta venta);
    List<Venta> listarVentas();
    int ventasPorProducto(int idProducto);
    BigDecimal totalVendido();
    Producto productoMasVendido();
}
