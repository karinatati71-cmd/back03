package co.edu.cesde.config;

import co.edu.cesde.app.services.SistemaVentas;
import co.edu.cesde.app.services.IClientesService;
import co.edu.cesde.app.services.IProductosService;
import co.edu.cesde.app.services.IVentasService;
import co.edu.cesde.app.services.impl.AlmacenVentas;
import co.edu.cesde.app.services.impl.ClientesServiceImpl;
import co.edu.cesde.app.services.impl.ProductosServiceImpl;
import co.edu.cesde.app.services.impl.VentasServiceImpl;
import co.edu.cesde.utils.LectorEntrada;

public final class CreadorSistemaVentas {

    private CreadorSistemaVentas() {
    }

    public static SistemaVentas crear() {
        AlmacenVentas almacenVentas = new AlmacenVentas();
        IClientesService clientes = new ClientesServiceImpl(almacenVentas);
        IProductosService productos = new ProductosServiceImpl(almacenVentas);
        IVentasService ventas = new VentasServiceImpl(almacenVentas);
        LectorEntrada lectorEntrada = new LectorEntrada();

        return new SistemaVentas(clientes, productos, ventas, lectorEntrada);
    }
}

