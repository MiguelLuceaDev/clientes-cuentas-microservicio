package org.seguros.colectivos.customeraccounts.domain.model.vo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DniTest {

    @Test
    void creaDniValidoYNormaliza() {
        Dni dni = Dni.of("12345678z");

        assertEquals("12345678Z", dni.getValor());
        assertEquals("12345678Z", dni.toString());
    }

    @Test
    void rechazaDniInvalido() {
        assertThrows(IllegalArgumentException.class, () -> Dni.of("12345678A"));
        assertThrows(IllegalArgumentException.class, () -> Dni.of("1234"));
        assertThrows(IllegalArgumentException.class, () -> Dni.of(null));
    }
}
