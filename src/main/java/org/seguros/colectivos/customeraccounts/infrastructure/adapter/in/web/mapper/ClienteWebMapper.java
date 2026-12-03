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

        ClienteResponse response = new ClienteResponse();
        response.setDni(cliente.getDni().getValor());
        response.setNombre(cliente.getNombre());
        response.setApellido1(cliente.getApellido1());
        response.setApellido2(cliente.getApellido2());
        response.setFechaNacimiento(cliente.getFechaNacimiento() != null ? cliente.getFechaNacimiento().formatear() : null);
        response.setCuentas(cuentas);
        return response;
    }

    public CuentaBancariaResponse toResponse(CuentaBancaria cuenta) {
        if (cuenta == null) {
            return null;
        }
        CuentaBancariaResponse response = new CuentaBancariaResponse();
        response.setId(cuenta.getId());
        response.setDniCliente(cuenta.getDniCliente().getValor());
        response.setTipoCuenta(cuenta.getTipoCuenta().name());
        response.setTotal(cuenta.getTotal().getValor() != null ? cuenta.getTotal().getValor().doubleValue() : null);
        return response;
    }
}
