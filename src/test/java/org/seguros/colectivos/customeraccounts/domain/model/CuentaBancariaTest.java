package org.seguros.colectivos.customeraccounts.domain.model;

import org.junit.jupiter.api.Test;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CuentaBancariaTest {

    @Test
    void creaCuentaValida() {
        CuentaBancaria cuenta = CuentaBancaria.crear(Dni.of("12345678Z"), TipoCuenta.PREMIUM, Saldo.of(new BigDecimal("150000")));

        assertNull(cuenta.getId());
        assertEquals("12345678Z", cuenta.getDniCliente().getValor());
        assertEquals(TipoCuenta.PREMIUM, cuenta.getTipoCuenta());
        assertEquals(new BigDecimal("150000"), cuenta.getTotal().getValor());
    }

    @Test
    void rechazaDatosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> Dni.of("12345678A"));
        assertThrows(IllegalArgumentException.class,
                () -> CuentaBancaria.crear(Dni.of("12345678Z"), null, Saldo.of(BigDecimal.TEN)));
        assertThrows(IllegalArgumentException.class, () -> Saldo.of(new BigDecimal("-1")));
    }

    @Test
    void actualizaSaldoValidandoValor() {
        CuentaBancaria cuenta = CuentaBancaria.crear(Dni.of("12345678Z"), TipoCuenta.NORMAL, Saldo.of(BigDecimal.TEN));

        cuenta.actualizarSaldo(Saldo.of(new BigDecimal("20.50")));

        assertEquals(new BigDecimal("20.50"), cuenta.getTotal().getValor());
        assertThrows(IllegalArgumentException.class, () -> Saldo.of(new BigDecimal("-0.01")));
    }
}
