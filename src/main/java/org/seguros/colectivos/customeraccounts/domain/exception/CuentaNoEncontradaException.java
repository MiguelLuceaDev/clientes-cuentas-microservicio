package org.seguros.colectivos.customeraccounts.domain.exception;

public class CuentaNoEncontradaException extends RuntimeException {

    public CuentaNoEncontradaException(Long idCuenta) {
        super("Cuenta bancaria no encontrada con id " + idCuenta);
    }
}
