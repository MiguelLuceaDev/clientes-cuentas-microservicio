package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web;

import org.junit.jupiter.api.Test;
import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.FechaNacimiento;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientePorDniUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientesConCuentaSuperiorAUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientesMayoresDeEdadUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientesUseCase;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.mapper.ClienteWebMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ClienteController.class)
@Import(ClienteWebMapper.class)
class ClienteControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ObtenerClientesUseCase obtenerClientesUseCase;

    @MockitoBean
    private ObtenerClientesMayoresDeEdadUseCase obtenerClientesMayoresDeEdadUseCase;

    @MockitoBean
    private ObtenerClientesConCuentaSuperiorAUseCase obtenerClientesConCuentaSuperiorAUseCase;

    @MockitoBean
    private ObtenerClientePorDniUseCase obtenerClientePorDniUseCase;

    @Test
    void getAllClientesDevuelveRespuestaOk() throws Exception {
        Cliente cliente = new Cliente(
                Dni.of("12345678Z"),
                "Ana",
                "López",
                "García",
                FechaNacimiento.of(LocalDate.of(1990, 5, 10)),
                List.of(new CuentaBancaria(1L, Dni.of("12345678Z"), TipoCuenta.PREMIUM, Saldo.of(new BigDecimal("1500.00"))))
        );
        when(obtenerClientesUseCase.obtenerTodos()).thenReturn(List.of(cliente));

        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].dni").value("12345678Z"))
                .andExpect(jsonPath("$[0].fechaNacimiento").value("10/05/1990"))
                .andExpect(jsonPath("$[0].cuentas[0].tipoCuenta").value("PREMIUM"))
                .andExpect(jsonPath("$[0].cuentas[0].total").value(1500.00));
    }

    @Test
    void getClienteByDniDevuelveClienteSolicitado() throws Exception {
        Cliente cliente = new Cliente(
                Dni.of("12345678Z"), "Ana", "López", "García",
                FechaNacimiento.of(LocalDate.of(1990, 5, 10)), List.of());
        when(obtenerClientePorDniUseCase.obtenerPorDni(any())).thenReturn(cliente);

        mockMvc.perform(get("/clientes/12345678Z"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.dni").value("12345678Z"))
                .andExpect(jsonPath("$.nombre").value("Ana"))
                .andExpect(jsonPath("$.apellido1").value("López"));
    }

    @Test
    void getClientesMayoresDeEdadDevuelveSoloMayores() throws Exception {
        Cliente mayor = new Cliente(Dni.of("12345678Z"), "Ana", "López", "García",
                FechaNacimiento.of(LocalDate.now().minusYears(20)), List.of());
        when(obtenerClientesMayoresDeEdadUseCase.obtenerMayoresDeEdad()).thenReturn(List.of(mayor));

        mockMvc.perform(get("/clientes/mayores-de-edad"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].dni").value("12345678Z"));
    }

    @Test
    void getClientesConCuentaSuperiorADevuelveFiltrados() throws Exception {
        Cliente cliente = new Cliente(Dni.of("12345678Z"), "Ana", "López", "García", null,
                List.of(new CuentaBancaria(1L, Dni.of("12345678Z"), TipoCuenta.PREMIUM, Saldo.of(new BigDecimal("150000")))));
        when(obtenerClientesConCuentaSuperiorAUseCase.obtenerConCuentaSuperiorA(100000.0))
                .thenReturn(List.of(cliente));

        mockMvc.perform(get("/clientes/con-cuenta-superior-a/100000.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].dni").value("12345678Z"));
    }
}
