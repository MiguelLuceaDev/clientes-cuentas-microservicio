package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence;

import lombok.RequiredArgsConstructor;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.port.out.CuentaBancariaRepositoryPort;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.CuentaBancariaEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.mapper.CuentaBancariaMapper;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository.CuentaBancariaJpaRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CuentaBancariaPersistenceAdapter implements CuentaBancariaRepositoryPort {

    private final CuentaBancariaJpaRepository cuentaBancariaJpaRepository;
    private final CuentaBancariaMapper cuentaBancariaMapper;

    @Override
    public Optional<CuentaBancaria> findById(Long id) {
        return cuentaBancariaJpaRepository.findById(id).map(cuentaBancariaMapper::toDomain);
    }

    @Override
    public CuentaBancaria save(CuentaBancaria cuenta) {
        CuentaBancariaEntity existente = cuentaBancariaJpaRepository.findById(cuenta.getId())
                .orElseThrow(() -> new IllegalArgumentException("Cuenta bancaria no encontrada con id " + cuenta.getId()));
        CuentaBancariaEntity entity = cuentaBancariaMapper.toEntity(cuenta, existente.getCliente());
        return cuentaBancariaMapper.toDomain(cuentaBancariaJpaRepository.save(entity));
    }
}
