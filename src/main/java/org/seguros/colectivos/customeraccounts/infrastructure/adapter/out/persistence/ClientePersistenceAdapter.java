package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.port.out.ClienteRepositoryPort;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.mapper.ClienteMapper;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository.ClienteJpaRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ClientePersistenceAdapter implements ClienteRepositoryPort {

    private final ClienteJpaRepository clienteJpaRepository;
    private final ClienteMapper clienteMapper;

    @Override
    public List<Cliente> findAllConCuentas() {
        return clienteJpaRepository.findAllWithCuentas().stream()
                .map(clienteMapper::toDomain)
                .toList();
    }

    @Override
    public List<Cliente> findMayoresDeEdad() {
        return findAllConCuentas().stream()
                .filter(Cliente::esMayorDeEdad)
                .toList();
    }

    @Override
    public List<Cliente> findConCuentaSuperiorA(BigDecimal cantidad) {
        return findAllConCuentas().stream()
                .filter(cliente -> cliente.tieneSaldoTotalSuperiorA(cantidad))
                .toList();
    }
}
