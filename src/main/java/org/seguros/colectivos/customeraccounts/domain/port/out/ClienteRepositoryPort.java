package org.seguros.colectivos.customeraccounts.domain.port.out;

import org.seguros.colectivos.customeraccounts.domain.model.Cliente;

import java.math.BigDecimal;
import java.util.List;

public interface ClienteRepositoryPort {

    List<Cliente> findAllConCuentas();

    List<Cliente> findMayoresDeEdad();

    List<Cliente> findConCuentaSuperiorA(BigDecimal cantidad);
}
