package co.edu.cesde.app.services.impl;

import java.util.List;


import co.edu.cesde.config.Cliente;
import co.edu.cesde.config.Producto;
import co.edu.cesde.domain.Exceptions.ClienteNoEncontradoException;


public interface IProductosService {
    void registrarProducto(Producto producto);
    List<Producto> listarProductos();
    Producto getProducto(int idProducto);
}

    public ClientesServiceImpl(AlmacenVentas almacenVentas) {
        this.almacenVentas = almacenVentas;
    }



    @Override
    public List<Cliente> listarClientes() {
        return almacenVentas.getClientes();
    }

    public AlmacenVentas getAlmacenVentas();

    public default int getIdCliente() {
        return idCliente;
    }

    @Override
    public Cliente getCliente() {
        return getCliente(0);
    }


    @Override
    public Cliente getCliente(int idCliente) {
        for (Cliente cliente : almacenVentas.getClientes()) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }
        throw new ClienteNoEncontradoException(idCliente);
    }
}

