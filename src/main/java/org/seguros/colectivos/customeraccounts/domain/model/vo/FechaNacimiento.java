package org.seguros.colectivos.customeraccounts.domain.model.vo;

import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

@Getter
@EqualsAndHashCode
public class FechaNacimiento {

    public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT);

    private final LocalDate valor;

    private FechaNacimiento(LocalDate valor) {
        this.valor = valor;
    }

    public static FechaNacimiento of(LocalDate fecha) {
        if (fecha == null) {
            return null;
        }
        if (fecha.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura");
        }
        return new FechaNacimiento(fecha);
    }

    public static FechaNacimiento parse(String fecha) {
        if (fecha == null || fecha.isBlank()) {
            return null;
        }
        try {
            return of(LocalDate.parse(fecha.trim(), FORMATO));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La fecha de nacimiento debe tener el formato dd/MM/yyyy", e);
        }
    }

    public String formatear() {
        return valor.format(FORMATO);
    }

    public boolean esMayorDeEdad() {
        return Period.between(valor, LocalDate.now()).getYears() >= 18;
    }

    @Override
    public String toString() {
        return formatear();
    }
}
