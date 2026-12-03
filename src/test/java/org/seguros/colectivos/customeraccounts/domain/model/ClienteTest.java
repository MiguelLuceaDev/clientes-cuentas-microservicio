package org.seguros.colectivos.customeraccounts.domain.model;

import org.junit.jupiter.api.Test;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.FechaNacimiento;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void creaClienteValidoYNormalizaDni() {
        Cliente cliente = new Cliente(Dni.of("12345678z"), " Juan ", "Pérez", null,
                FechaNacimiento.of(LocalDate.of(1990, 5, 10)), List.of());

        assertEquals("12345678Z", cliente.getDni().getValor());
        assertEquals("Juan", cliente.getNombre());
        assertNull(cliente.getApellido2());
    }

    @Test
    void validaMayorDeEdadYFechaFutura() {
        Cliente mayor = new Cliente(Dni.of("12345678Z"), "Ana", "López", null,
                FechaNacimiento.of(LocalDate.now().minusYears(20)), List.of());
        Cliente menor = new Cliente(Dni.of("87654321X"), "Luis", "García", null,
                FechaNacimiento.of(LocalDate.now().minusYears(17)), List.of());

        assertTrue(mayor.esMayorDeEdad());
        assertFalse(menor.esMayorDeEdad());
        assertThrows(IllegalArgumentException.class,
                () -> FechaNacimiento.of(LocalDate.now().plusDays(1)));
    }
}
