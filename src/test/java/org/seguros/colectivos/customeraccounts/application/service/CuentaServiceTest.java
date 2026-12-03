package org.seguros.colectivos.customeraccounts.application.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.seguros.colectivos.customeraccounts.domain.exception.CuentaNoEncontradaException;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;
import org.seguros.colectivos.customeraccounts.domain.port.out.ClienteRepositoryPort;
import org.seguros.colectivos.customeraccounts.domain.port.out.CuentaBancariaRepositoryPort;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CuentaServiceTest {

    @Mock
    private ClienteRepositoryPort clienteRepositoryPort;

    @Mock
    private CuentaBancariaRepositoryPort cuentaBancariaRepositoryPort;

    @InjectMocks
    private CuentaService cuentaService;

    @Test
    void crearCuentaParaClienteExistente() {
        Dni dni = Dni.of("12345678Z");
        Cliente existente = new Cliente(dni, "Ana", "López", null, null, new ArrayList<>());
        when(clienteRepositoryPort.findByDni(dni)).thenReturn(Optional.of(existente));
        when(clienteRepositoryPort.save(any(Cliente.class))).thenAnswer(inv -> {
            Cliente c = inv.getArgument(0);
            // simula id generado en la cuenta nueva
            CuentaBancaria ultima = c.getCuentas().get(c.getCuentas().size() - 1);
            Cliente guardado = new Cliente(c.getDni(), c.getNombre(), c.getApellido1(), c.getApellido2(), c.getFechaNacimiento(), new ArrayList<>());
            for (int i = 0; i < c.getCuentas().size() - 1; i++) {
                guardado.agregarCuenta(c.getCuentas().get(i));
            }
            guardado.agregarCuenta(new CuentaBancaria(10L, ultima.getDniCliente(), ultima.getTipoCuenta(), ultima.getTotal()));
            return guardado;
        });

        CuentaBancaria creada = cuentaService.crear(dni, TipoCuenta.NORMAL, Saldo.of(new BigDecimal("100.00")));

        assertEquals(10L, creada.getId());
        assertEquals("12345678Z", creada.getDniCliente().getValor());
        assertEquals(TipoCuenta.NORMAL, creada.getTipoCuenta());
        verify(clienteRepositoryPort).save(any(Cliente.class));
    }

    @Test
    void crearCuentaParaClienteNuevo() {
        Dni dni = Dni.of("87654321X");
        when(clienteRepositoryPort.findByDni(dni)).thenReturn(Optional.empty());
        when(clienteRepositoryPort.save(any(Cliente.class))).thenAnswer(inv -> {
            Cliente c = inv.getArgument(0);
            CuentaBancaria ultima = c.getCuentas().get(c.getCuentas().size() - 1);
            Cliente guardado = new Cliente(c.getDni(), c.getNombre(), c.getApellido1(), c.getApellido2(), c.getFechaNacimiento(), new ArrayList<>());
            guardado.agregarCuenta(new CuentaBancaria(1L, ultima.getDniCliente(), ultima.getTipoCuenta(), ultima.getTotal()));
            return guardado;
        });

        CuentaBancaria creada = cuentaService.crear(dni, TipoCuenta.PREMIUM, Saldo.of(new BigDecimal("500.00")));

        assertEquals(1L, creada.getId());
        assertEquals("87654321X", creada.getDniCliente().getValor());
        verify(clienteRepositoryPort).save(argThat(c ->
                c.getDni().getValor().equals("87654321X") && c.getNombre() == null && c.getCuentas().size() == 1));
    }

    @Test
    void actualizarSaldoActualizaCuentaExistente() {
        CuentaBancaria cuenta = new CuentaBancaria(1L, Dni.of("12345678Z"), TipoCuenta.PREMIUM, Saldo.of(new BigDecimal("100.00")));
        when(cuentaBancariaRepositoryPort.findById(1L)).thenReturn(Optional.of(cuenta));
        when(cuentaBancariaRepositoryPort.save(any(CuentaBancaria.class))).thenAnswer(inv -> inv.getArgument(0));

        CuentaBancaria actualizada = cuentaService.actualizarSaldo(1L, Saldo.of(new BigDecimal("200.00")));

        assertEquals(new BigDecimal("200.00"), actualizada.getTotal().getValor());
        assertEquals(1L, actualizada.getId());
        verify(cuentaBancariaRepositoryPort).save(any(CuentaBancaria.class));
    }

    @Test
    void actualizarSaldoLanzaExcepcionSiCuentaNoExiste() {
        when(cuentaBancariaRepositoryPort.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CuentaNoEncontradaException.class,
                () -> cuentaService.actualizarSaldo(99L, Saldo.of(new BigDecimal("200.00"))));
        verify(cuentaBancariaRepositoryPort, never()).save(any());
    }
}
