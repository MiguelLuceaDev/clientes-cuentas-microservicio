package org.seguros.colectivos.customeraccounts.domain.port.in;

import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;

public interface ActualizarSaldoCuentaUseCase {

    CuentaBancaria actualizarSaldo(Long idCuenta, Saldo nuevoTotal);
}
