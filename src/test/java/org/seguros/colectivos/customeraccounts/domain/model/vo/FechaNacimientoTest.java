package org.seguros.colectivos.customeraccounts.domain.model.vo;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class FechaNacimientoTest {

    @Test
    void parseaYFormateaDdMmYyyy() {
        FechaNacimiento fecha = FechaNacimiento.parse("12/09/1959");

        assertEquals(LocalDate.of(1959, 9, 12), fecha.getValor());
        assertEquals("12/09/1959", fecha.formatear());
        assertThrows(IllegalArgumentException.class, () -> FechaNacimiento.parse("1959-09-12"));
    }

    @Test
    void rechazaFechaFutura() {
        assertThrows(IllegalArgumentException.class, () -> FechaNacimiento.of(LocalDate.now().plusDays(1)));
    }

    @Test
    void validaMayorDeEdadIncluyendoLimite18Anios() {
        assertTrue(FechaNacimiento.of(LocalDate.now().minusYears(18)).esMayorDeEdad());
        assertTrue(FechaNacimiento.of(LocalDate.now().minusYears(30)).esMayorDeEdad());
        assertFalse(FechaNacimiento.of(LocalDate.now().minusYears(18).plusDays(1)).esMayorDeEdad());
    }
}
