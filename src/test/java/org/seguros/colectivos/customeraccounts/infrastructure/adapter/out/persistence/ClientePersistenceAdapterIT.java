package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence;

import org.junit.jupiter.api.Test;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;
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

    @Test
    void findMayoresDeEdadDevuelveSoloClientesConEdadMayorOIgualA18() {
        ClienteEntity mayor = new ClienteEntity("12345678Z", "Ana", "López", "García", LocalDate.now().minusYears(20));
        mayor.getCuentas().add(new CuentaBancariaEntity(null, mayor, TipoCuentaEntity.NORMAL, new BigDecimal("100.00")));

        ClienteEntity menor = new ClienteEntity("87654321X", "Luis", "Pérez", "Soto", LocalDate.now().minusYears(16));
        menor.getCuentas().add(new CuentaBancariaEntity(null, menor, TipoCuentaEntity.JUNIOR, new BigDecimal("50.00")));

        clienteJpaRepository.saveAll(List.of(mayor, menor));

        List<Cliente> resultado = clientePersistenceAdapter.findMayoresDeEdad();

        assertEquals(1, resultado.size());
        assertEquals("12345678Z", resultado.get(0).getDni().getValor());
        assertTrue(resultado.get(0).esMayorDeEdad());
    }

    @Test
    void findConCuentaSuperiorAFiltraPorSumaTotalDeCuentas() {
        ClienteEntity supera = new ClienteEntity("12345678Z", "Ana", "López", "García", LocalDate.of(1990, 1, 1));
        supera.getCuentas().add(new CuentaBancariaEntity(null, supera, TipoCuentaEntity.NORMAL, new BigDecimal("600.00")));
        supera.getCuentas().add(new CuentaBancariaEntity(null, supera, TipoCuentaEntity.PREMIUM, new BigDecimal("500.00")));

        ClienteEntity noSupera = new ClienteEntity("87654321X", "Luis", "Pérez", "Soto", LocalDate.of(1991, 2, 2));
        noSupera.getCuentas().add(new CuentaBancariaEntity(null, noSupera, TipoCuentaEntity.JUNIOR, new BigDecimal("1000.00")));

        clienteJpaRepository.saveAll(List.of(supera, noSupera));

        List<Cliente> resultado = clientePersistenceAdapter.findConCuentaSuperiorA(new BigDecimal("1000"));

        assertEquals(1, resultado.size());
        assertEquals("12345678Z", resultado.get(0).getDni().getValor());
        assertTrue(resultado.get(0).tieneSaldoTotalSuperiorA(new BigDecimal("1000")));
    }

    @Test
    void saveGuardaClienteNuevoConCuenta() {
        Dni dni = Dni.of("12345678Z");
        Cliente nuevo = new Cliente(dni, null, null, null, null, new java.util.ArrayList<>());
        nuevo.agregarCuenta(CuentaBancaria.crear(dni, TipoCuenta.NORMAL, Saldo.of(new BigDecimal("100.00"))));

        Cliente guardado = clientePersistenceAdapter.save(nuevo);

        assertNotNull(guardado.getDni());
        assertEquals(1, guardado.getCuentas().size());
        assertNotNull(guardado.getCuentas().get(0).getId());
    }

    @Test
    void saveAgregaCuentaAClienteExistente() {
        ClienteEntity existente = new ClienteEntity("12345678Z", "Ana", "López", null, null);
        existente.getCuentas().add(new CuentaBancariaEntity(null, existente, TipoCuentaEntity.NORMAL, new BigDecimal("50.00")));
        clienteJpaRepository.save(existente);

        Cliente cliente = clientePersistenceAdapter.findByDni(Dni.of("12345678Z")).orElseThrow();
        cliente.agregarCuenta(CuentaBancaria.crear(Dni.of("12345678Z"), TipoCuenta.PREMIUM, Saldo.of(new BigDecimal("200.00"))));

        Cliente guardado = clientePersistenceAdapter.save(cliente);

        assertEquals(2, guardado.getCuentas().size());
    }
}
