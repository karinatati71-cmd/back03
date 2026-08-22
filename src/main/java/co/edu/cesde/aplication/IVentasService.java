package co.edu.cesde.aplication;

import co.edu.cesde.config.Producto;

import java.math.BigDecimal;
import java.util.List;

public interface IVentasService {

    abstract boolean registrarVenta(Venta venta);
    List<Venta> listarVentas();
    int ventasPorProducto(int idProducto);
    BigDecimal totalVendido();
    Producto productoMasVendido();
}
