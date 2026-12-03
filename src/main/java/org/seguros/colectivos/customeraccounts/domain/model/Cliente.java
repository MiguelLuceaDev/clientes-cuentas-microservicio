package org.seguros.colectivos.customeraccounts.domain.model;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.FechaNacimiento;

import java.math.BigDecimal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
@EqualsAndHashCode(of = "dni")
public class Cliente {

    private Dni dni;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private FechaNacimiento fechaNacimiento;

    @Getter(AccessLevel.NONE)
    private final List<CuentaBancaria> cuentas;

    public Cliente(Dni dni, String nombre, String apellido1, String apellido2, FechaNacimiento fechaNacimiento,
                   List<CuentaBancaria> cuentas) {
        if (dni == null) {
            throw new IllegalArgumentException("El DNI es obligatorio");
        }
        this.dni = dni;
        this.nombre = normalizarTextoOpcional(nombre);
        this.apellido1 = normalizarTextoOpcional(apellido1);
        this.apellido2 = normalizarTextoOpcional(apellido2);
        this.fechaNacimiento = fechaNacimiento;
        this.cuentas = cuentas == null ? new ArrayList<>() : new ArrayList<>(cuentas);
    }

    private static String normalizarTextoOpcional(String valor) {
        if (valor == null) {
            return null;
        }
        String normalizado = valor.trim();
        return normalizado.isEmpty() ? null : normalizado;
    }

    public boolean esMayorDeEdad() {
        return fechaNacimiento != null && fechaNacimiento.esMayorDeEdad();
    }

    public BigDecimal saldoTotal() {
        return cuentas.stream()
                .map(cuenta -> cuenta.getTotal().getValor())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean tieneSaldoTotalSuperiorA(Double cantidad) {
        return cantidad != null && saldoTotal().compareTo(BigDecimal.valueOf(cantidad)) > 0;
    }

    public void agregarCuenta(CuentaBancaria cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta bancaria es obligatoria");
        }
        this.cuentas.add(cuenta);
    }

    public List<CuentaBancaria> getCuentas() {
        return Collections.unmodifiableList(cuentas);
    }
}
