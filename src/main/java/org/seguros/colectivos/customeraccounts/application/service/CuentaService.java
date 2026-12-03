package org.seguros.colectivos.customeraccounts.application.service;

import lombok.RequiredArgsConstructor;
import org.seguros.colectivos.customeraccounts.domain.exception.CuentaNoEncontradaException;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;
import org.seguros.colectivos.customeraccounts.domain.port.in.ActualizarSaldoCuentaUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.CrearCuentaUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.out.ClienteRepositoryPort;
import org.seguros.colectivos.customeraccounts.domain.port.out.CuentaBancariaRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CuentaService implements CrearCuentaUseCase, ActualizarSaldoCuentaUseCase {

    private final ClienteRepositoryPort clienteRepositoryPort;
    private final CuentaBancariaRepositoryPort cuentaBancariaRepositoryPort;

    @Override
    public CuentaBancaria crear(Dni dniCliente, TipoCuenta tipoCuenta, Saldo total) {
        Cliente cliente = clienteRepositoryPort.findByDni(dniCliente)
                .orElseGet(() -> new Cliente(dniCliente, null, null, null, null, new ArrayList<>()));

        CuentaBancaria cuenta = CuentaBancaria.crear(dniCliente, tipoCuenta, total);
        cliente.agregarCuenta(cuenta);

        Cliente guardado = clienteRepositoryPort.save(cliente);
        return guardado.getCuentas().get(guardado.getCuentas().size() - 1);
    }

    @Override
    public CuentaBancaria actualizarSaldo(Long idCuenta, Saldo nuevoTotal) {
        CuentaBancaria cuenta = cuentaBancariaRepositoryPort.findById(idCuenta)
                .orElseThrow(() -> new CuentaNoEncontradaException(idCuenta));
        cuenta.actualizarSaldo(nuevoTotal);
        return cuentaBancariaRepositoryPort.save(cuenta);
    }
}
