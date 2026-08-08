package co.edu.cesde.app.services.impl;

import co.edu.cesde.domain.Exceptions.ClienteNoEncontradoException;
import co.edu.cesde.config.Cliente;
import co.edu.cesde.app.services.IClientesService;

import java.util.List;

public class ClientesServiceImpl implements IClientesService {

    private final AlmacenVentas almacenVentas;
    private int idCliente;


    public ClientesServiceImpl(AlmacenVentas almacenVentas) {
        this.almacenVentas = almacenVentas;
    }

    @Override
    public void registrarCliente(Cliente cliente) {
        almacenVentas.getClientes().add(cliente);
    }

    @Override
    public List<Cliente> listarClientes() {
        return almacenVentas.getClientes();
    }

    public AlmacenVentas getAlmacenVentas() {
        return almacenVentas;
    }

    public int getIdCliente() {
        return idCliente;
    }

    @Override
    public Cliente getCliente(int idCliente) {
        this.idCliente = idCliente;
        for (Cliente cliente : almacenVentas.getClientes()) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }
        return null;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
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

