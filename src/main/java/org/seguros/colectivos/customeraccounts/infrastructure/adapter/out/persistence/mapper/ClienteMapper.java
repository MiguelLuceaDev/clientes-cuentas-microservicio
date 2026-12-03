package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.mapper;

import lombok.RequiredArgsConstructor;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.FechaNacimiento;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.CuentaBancariaEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ClienteMapper {

    private final CuentaBancariaMapper cuentaBancariaMapper;

    public Cliente toDomain(ClienteEntity entity) {
        if (entity == null) {
            return null;
        }
        List<CuentaBancaria> cuentas = entity.getCuentas() == null ? new ArrayList<>()
                : entity.getCuentas().stream()
                .map(cuentaBancariaMapper::toDomain)
                .collect(Collectors.toList());

        return new Cliente(
                Dni.of(entity.getDni()),
                entity.getNombre(),
                entity.getApellido1(),
                entity.getApellido2(),
                FechaNacimiento.of(entity.getFechaNacimiento()),
                cuentas
        );
    }

    public ClienteEntity toEntity(Cliente domain) {
        if (domain == null) {
            return null;
        }
        ClienteEntity entity = new ClienteEntity();
        entity.setDni(domain.getDni().getValor());
        entity.setNombre(domain.getNombre());
        entity.setApellido1(domain.getApellido1());
        entity.setApellido2(domain.getApellido2());
        entity.setFechaNacimiento(domain.getFechaNacimiento() != null ? domain.getFechaNacimiento().getValor() : null);

        List<CuentaBancariaEntity> cuentas = domain.getCuentas() == null ? new ArrayList<>()
                : domain.getCuentas().stream()
                .map(cuenta -> cuentaBancariaMapper.toEntity(cuenta, entity))
                .collect(Collectors.toList());
        entity.setCuentas(cuentas);

        return entity;
    }
}
