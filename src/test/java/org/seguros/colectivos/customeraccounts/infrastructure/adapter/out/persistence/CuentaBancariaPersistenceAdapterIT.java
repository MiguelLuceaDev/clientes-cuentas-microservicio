package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence;

import org.junit.jupiter.api.Test;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.CuentaBancariaEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.TipoCuentaEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.mapper.CuentaBancariaMapper;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository.ClienteJpaRepository;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository.CuentaBancariaJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import({CuentaBancariaPersistenceAdapter.class, CuentaBancariaMapper.class})
class CuentaBancariaPersistenceAdapterIT {

    @Autowired
    private ClienteJpaRepository clienteJpaRepository;

    @Autowired
    private CuentaBancariaJpaRepository cuentaBancariaJpaRepository;

    @Autowired
    private CuentaBancariaPersistenceAdapter cuentaBancariaPersistenceAdapter;

    @Test
    void findByIdDevuelveCuentaDelDominio() {
        ClienteEntity cliente = new ClienteEntity("12345678Z", "Ana", "López", "García", LocalDate.of(1990, 5, 10));
        CuentaBancariaEntity cuenta = new CuentaBancariaEntity(null, cliente, TipoCuentaEntity.PREMIUM, new BigDecimal("1500.00"));
        cliente.getCuentas().add(cuenta);
        clienteJpaRepository.save(cliente);
        Long idCuenta = cliente.getCuentas().get(0).getId();

        Optional<CuentaBancaria> resultado = cuentaBancariaPersistenceAdapter.findById(idCuenta);

        assertTrue(resultado.isPresent());
        assertEquals(idCuenta, resultado.get().getId());
        assertEquals("12345678Z", resultado.get().getDniCliente().getValor());
        assertEquals(TipoCuenta.PREMIUM, resultado.get().getTipoCuenta());
        assertEquals(new BigDecimal("1500.00"), resultado.get().getTotal().getValor());
    }

    @Test
    void saveActualizaSaldoDeCuentaExistente() {
        ClienteEntity cliente = new ClienteEntity("12345678Z", "Ana", "López", "García", LocalDate.of(1990, 5, 10));
        CuentaBancariaEntity cuenta = new CuentaBancariaEntity(null, cliente, TipoCuentaEntity.NORMAL, new BigDecimal("100.00"));
        cliente.getCuentas().add(cuenta);
        clienteJpaRepository.save(cliente);
        Long idCuenta = cliente.getCuentas().get(0).getId();

        CuentaBancaria dominio = cuentaBancariaPersistenceAdapter.findById(idCuenta).orElseThrow();
        dominio.actualizarSaldo(Saldo.of(new BigDecimal("250.00")));

        CuentaBancaria guardada = cuentaBancariaPersistenceAdapter.save(dominio);

        assertEquals(new BigDecimal("250.00"), guardada.getTotal().getValor());
        CuentaBancariaEntity persistida = cuentaBancariaJpaRepository.findById(idCuenta).orElseThrow();
        assertEquals(new BigDecimal("250.00"), persistida.getTotal());
    }
}
