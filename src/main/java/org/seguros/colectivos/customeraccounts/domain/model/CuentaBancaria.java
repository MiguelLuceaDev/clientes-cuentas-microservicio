package org.seguros.colectivos.customeraccounts.domain.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;

@Getter
@EqualsAndHashCode(of = "id")
public class CuentaBancaria {

    private Long id;
    private Dni dniCliente;
    private TipoCuenta tipoCuenta;
    private Saldo total;

    public CuentaBancaria(Long id, Dni dniCliente, TipoCuenta tipoCuenta, Saldo total) {
        if (dniCliente == null) {
            throw new IllegalArgumentException("El DNI del cliente es obligatorio");
        }
        if (tipoCuenta == null) {
            throw new IllegalArgumentException("El tipo de cuenta es obligatorio");
        }
        if (total == null) {
            throw new IllegalArgumentException("El total es obligatorio");
        }
        this.id = id;
        this.dniCliente = dniCliente;
        this.tipoCuenta = tipoCuenta;
        this.total = total;
    }

    public static CuentaBancaria crear(Dni dniCliente, TipoCuenta tipoCuenta, Saldo total) {
        return new CuentaBancaria(null, dniCliente, tipoCuenta, total);
    }

    public void actualizarSaldo(Saldo nuevoTotal) {
        if (nuevoTotal == null) {
            throw new IllegalArgumentException("El total es obligatorio");
        }
        this.total = nuevoTotal;
    }
}
