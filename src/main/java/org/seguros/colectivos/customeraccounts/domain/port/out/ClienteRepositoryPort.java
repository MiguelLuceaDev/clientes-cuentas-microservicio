package org.seguros.colectivos.customeraccounts.domain.port.out;

import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryPort {

    List<Cliente> findAllConCuentas();

    List<Cliente> findMayoresDeEdad();

    List<Cliente> findConCuentaSuperiorA(BigDecimal cantidad);

    Optional<Cliente> findByDni(Dni dni);

    Cliente save(Cliente cliente);
}
