package org.seguros.colectivos.customeraccounts.application.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.FechaNacimiento;
import org.seguros.colectivos.customeraccounts.domain.port.out.ClienteRepositoryPort;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepositoryPort clienteRepositoryPort;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    void obtenerTodosDevuelveClientesDelRepositorio() {
        List<Cliente> clientes = List.of(new Cliente(Dni.of("12345678Z"), "Ana", "López", null, null, List.of()));
        when(clienteRepositoryPort.findAllConCuentas()).thenReturn(clientes);

        List<Cliente> resultado = clienteService.obtenerTodos();

        assertEquals(clientes, resultado);
        verify(clienteRepositoryPort).findAllConCuentas();
    }

    @Test
    void obtenerMayoresDeEdadDevuelveClientesDelRepositorio() {
        List<Cliente> mayores = List.of(new Cliente(
                Dni.of("12345678Z"), "Ana", "López", null,
                FechaNacimiento.of(LocalDate.now().minusYears(20)), List.of()));
        when(clienteRepositoryPort.findMayoresDeEdad()).thenReturn(mayores);

        List<Cliente> resultado = clienteService.obtenerMayoresDeEdad();

        assertEquals(mayores, resultado);
        verify(clienteRepositoryPort).findMayoresDeEdad();
    }

    @Test
    void obtenerConCuentaSuperiorADevuelveClientesDelRepositorio() {
        BigDecimal cantidad = new BigDecimal("1000");
        List<Cliente> clientes = List.of(new Cliente(Dni.of("12345678Z"), "Ana", "López", null, null, List.of()));
        when(clienteRepositoryPort.findConCuentaSuperiorA(cantidad)).thenReturn(clientes);

        List<Cliente> resultado = clienteService.obtenerConCuentaSuperiorA(cantidad);

        assertEquals(clientes, resultado);
        verify(clienteRepositoryPort).findConCuentaSuperiorA(cantidad);
    }
}
