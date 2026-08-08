package co.edu.cesde.app.services;

import co.edu.cesde.config.Cliente;

import java.util.List;

public interface IClientesService {

    void registrarCliente(Cliente cliente);
    List<Cliente> listarClientes();
    Cliente getCliente(int idCliente);
}

