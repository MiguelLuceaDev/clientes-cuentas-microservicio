package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.mapper;

import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto.ClienteResponse;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto.CuentaBancariaResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClienteWebMapper {

    public ClienteResponse toResponse(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        List<CuentaBancariaResponse> cuentas = cliente.getCuentas() == null ? List.of()
                : cliente.getCuentas().stream().map(this::toResponse).toList();
        return ClienteResponse.builder()
                .dni(cliente.getDni().getValor())
                .nombre(cliente.getNombre())
                .apellido1(cliente.getApellido1())
                .apellido2(cliente.getApellido2())
                .fechaNacimiento(cliente.getFechaNacimiento() != null ? cliente.getFechaNacimiento().formatear() : null)
                .cuentas(cuentas)
                .build();
    }

    public CuentaBancariaResponse toResponse(CuentaBancaria cuenta) {
        if (cuenta == null) {
            return null;
        }
        return CuentaBancariaResponse.builder()
                .id(cuenta.getId())
                .dniCliente(cuenta.getDniCliente().getValor())
                .tipoCuenta(cuenta.getTipoCuenta().name())
                .total(cuenta.getTotal().getValor())
                .build();
    }
}
