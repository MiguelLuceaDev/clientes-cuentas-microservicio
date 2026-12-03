package org.seguros.colectivos.customeraccounts.domain.model.vo;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class SaldoTest {

    @Test
    void creaSaldoValido() {
        Saldo saldo = Saldo.of(new BigDecimal("100.50"));

        assertEquals(new BigDecimal("100.50"), saldo.getValor());
        assertEquals("100.50", saldo.toString());
    }

    @Test
    void rechazaSaldoNuloONegativo() {
        assertThrows(IllegalArgumentException.class, () -> Saldo.of(null));
        assertThrows(IllegalArgumentException.class, () -> Saldo.of(new BigDecimal("-0.01")));
    }
}
