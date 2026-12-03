package org.seguros.colectivos.customeraccounts.domain.port.out;

import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;

import java.util.Optional;

public interface CuentaBancariaRepositoryPort {

    Optional<CuentaBancaria> findById(Long id);

    CuentaBancaria save(CuentaBancaria cuenta);
}
