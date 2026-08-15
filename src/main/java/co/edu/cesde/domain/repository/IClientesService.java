package co.edu.cesde.domain.repository;

import co.edu.cesde.config.Cliente;

public interface IClientesService {
    void registrarCliente(Cliente cliente);

    Cliente[] listarClientes();

    Cliente getCliente(int idCliente);
}
