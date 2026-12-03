package org.seguros.colectivos.customeraccounts.application.service;

import lombok.RequiredArgsConstructor;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientesMayoresDeEdadUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientesUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.out.ClienteRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService implements ObtenerClientesUseCase, ObtenerClientesMayoresDeEdadUseCase {

    private final ClienteRepositoryPort clienteRepositoryPort;

    @Override
    public List<Cliente> obtenerTodos() {
        return clienteRepositoryPort.findAllConCuentas();
    }

    @Override
    public List<Cliente> obtenerMayoresDeEdad() {
        return clienteRepositoryPort.findMayoresDeEdad();
    }
}
