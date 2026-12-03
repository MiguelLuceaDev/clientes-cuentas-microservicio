package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.mapper;

import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.CuentaBancariaEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.TipoCuentaEntity;
import org.springframework.stereotype.Component;

@Component
public class CuentaBancariaMapper {

    public CuentaBancaria toDomain(CuentaBancariaEntity entity) {
        if (entity == null) {
            return null;
        }
        String dniCliente = entity.getCliente() != null ? entity.getCliente().getDni() : null;
        return new CuentaBancaria(
                entity.getId(),
                Dni.of(dniCliente),
                toDomainTipoCuenta(entity.getTipoCuenta()),
                Saldo.of(entity.getTotal())
        );
    }

    public CuentaBancariaEntity toEntity(CuentaBancaria domain, ClienteEntity clienteEntity) {
        if (domain == null) {
            return null;
        }
        CuentaBancariaEntity entity = new CuentaBancariaEntity();
        entity.setId(domain.getId());
        entity.setCliente(clienteEntity);
        entity.setTipoCuenta(toEntityTipoCuenta(domain.getTipoCuenta()));
        entity.setTotal(domain.getTotal().getValor());
        return entity;
    }

    public TipoCuenta toDomainTipoCuenta(TipoCuentaEntity entityTipo) {
        if (entityTipo == null) {
            return null;
        }
        return TipoCuenta.valueOf(entityTipo.name());
    }

    public TipoCuentaEntity toEntityTipoCuenta(TipoCuenta domainTipo) {
        if (domainTipo == null) {
            return null;
        }
        return TipoCuentaEntity.valueOf(domainTipo.name());
    }
}
