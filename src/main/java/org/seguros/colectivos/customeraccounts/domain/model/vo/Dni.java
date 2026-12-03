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
        int numero = Integer.parseInt(normalizado.substring(0, 8));
        char letraEsperada = LETRAS.charAt(numero % 23);
        if (normalizado.charAt(8) != letraEsperada) {
            throw new IllegalArgumentException("La letra del DNI no es válida");
        }
        return new Dni(normalizado);
    }

    @Override
    public String toString() {
        return valor;
    }
}
