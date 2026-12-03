package org.seguros.colectivos.customeraccounts.domain.model.vo;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class Dni {

    private static final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";

    private final String valor;

    private Dni(String valor) {
        this.valor = valor;
    }

    public static Dni of(String dni) {
        if (dni == null || dni.isBlank()) {
            throw new IllegalArgumentException("El DNI es obligatorio");
        }
        String normalizado = dni.trim().toUpperCase();
        if (!normalizado.matches("^\\d{8}[A-Z]$")) {
            throw new IllegalArgumentException("El DNI debe tener 8 dígitos y una letra mayúscula");
        }
        return new Dni(normalizado);
    }

    @Override
    public String toString() {
        return valor;
    }
}
