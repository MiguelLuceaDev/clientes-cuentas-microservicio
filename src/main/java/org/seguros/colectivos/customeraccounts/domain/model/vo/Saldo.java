package org.seguros.colectivos.customeraccounts.domain.model.vo;

import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@EqualsAndHashCode
public class Saldo {

    private final BigDecimal valor;

    private Saldo(BigDecimal valor) {
        this.valor = valor;
    }

    public static Saldo of(BigDecimal valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El total es obligatorio");
        }
        if (valor.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El total no puede ser negativo");
        }
        return new Saldo(valor);
    }

    @Override
    public String toString() {
        return valor.toString();
    }
}
