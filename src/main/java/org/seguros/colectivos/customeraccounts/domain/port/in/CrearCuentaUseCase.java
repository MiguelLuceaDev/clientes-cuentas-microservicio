package org.seguros.colectivos.customeraccounts.domain.port.in;

import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;

public interface CrearCuentaUseCase {

    CuentaBancaria crear(Dni dniCliente, TipoCuenta tipoCuenta, Saldo total);
}
