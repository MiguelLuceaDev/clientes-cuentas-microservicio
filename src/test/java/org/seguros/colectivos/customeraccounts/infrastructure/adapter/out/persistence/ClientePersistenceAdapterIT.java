package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence;

import org.junit.jupiter.api.Test;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.CuentaBancariaEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.TipoCuentaEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.mapper.ClienteMapper;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.mapper.CuentaBancariaMapper;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository.ClienteJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@Import({ClientePersistenceAdapter.class, ClienteMapper.class, CuentaBancariaMapper.class})
class ClientePersistenceAdapterIT {

    @Autowired
    private ClienteJpaRepository clienteJpaRepository;

    @Autowired
    private ClientePersistenceAdapter clientePersistenceAdapter;

    @Test
    void findAllConCuentasDevuelveClientesDelDominio() {
        ClienteEntity cliente = new ClienteEntity("12345678Z", "Ana", "López", "García", LocalDate.of(1990, 5, 10));
        CuentaBancariaEntity cuenta = new CuentaBancariaEntity(null, cliente, TipoCuentaEntity.PREMIUM, new BigDecimal("1500.00"));
        cliente.getCuentas().add(cuenta);
        clienteJpaRepository.save(cliente);

        List<Cliente> resultado = clientePersistenceAdapter.findAllConCuentas();

        assertEquals(1, resultado.size());
        Cliente obtenido = resultado.get(0);
        assertEquals("12345678Z", obtenido.getDni().getValor());
        assertEquals(1, obtenido.getCuentas().size());
        assertEquals(new BigDecimal("1500.00"), obtenido.getCuentas().get(0).getTotal().getValor());
        assertEquals("PREMIUM", obtenido.getCuentas().get(0).getTipoCuenta().name());
    }
}
