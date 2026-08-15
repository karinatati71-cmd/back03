package co.edu.cesde.app.services.impl;


import co.edu.cesde.config.Cliente;
import co.edu.cesde.domain.repository.IClientesService;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public
class ClientesServiceImpl implements IClientesService {


    public ClientesServiceImpl(AlmacenVentas almacenVentas) {
    }

    public void registrarCliente(Cliente cliente) {

    }

    List<Cliente> listarClientes() {
        return null;
    }

    Cliente getCliente(int idCliente) {
        return null;
    }
}

