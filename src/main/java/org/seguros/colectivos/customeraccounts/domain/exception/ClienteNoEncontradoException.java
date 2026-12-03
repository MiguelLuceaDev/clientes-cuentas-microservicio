package org.seguros.colectivos.customeraccounts.domain.exception;

public class ClienteNoEncontradoException extends RuntimeException {

    public ClienteNoEncontradoException(String dni) {
        super("Cliente no encontrado con DNI " + dni);
    }
}
