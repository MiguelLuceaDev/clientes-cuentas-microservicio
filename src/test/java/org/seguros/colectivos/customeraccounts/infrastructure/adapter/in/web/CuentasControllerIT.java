package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web;

import org.junit.jupiter.api.Test;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;
import org.seguros.colectivos.customeraccounts.domain.port.in.ActualizarSaldoCuentaUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.CrearCuentaUseCase;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.mapper.ClienteWebMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CuentasController.class)
@Import(ClienteWebMapper.class)
class CuentasControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CrearCuentaUseCase crearCuentaUseCase;

    @MockitoBean
    private ActualizarSaldoCuentaUseCase actualizarSaldoCuentaUseCase;

    @Test
    void createCuentaDevuelve201() throws Exception {
        CuentaBancaria cuenta = new CuentaBancaria(1L, Dni.of("12345678Z"), TipoCuenta.NORMAL, Saldo.of(new BigDecimal("50000")));
        when(crearCuentaUseCase.crear(any(), any(), any())).thenReturn(cuenta);

        mockMvc.perform(post("/cuentas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "dniCliente": "12345678Z",
                                  "tipoCuenta": "NORMAL",
                                  "total": 50000
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.dniCliente").value("12345678Z"))
                .andExpect(jsonPath("$.tipoCuenta").value("NORMAL"))
                .andExpect(jsonPath("$.total").value(50000));
    }

    @Test
    void updateSaldoCuentaDevuelveCuentaActualizada() throws Exception {
        CuentaBancaria cuenta = new CuentaBancaria(1L, Dni.of("12345678Z"), TipoCuenta.PREMIUM, Saldo.of(new BigDecimal("180000")));
        when(actualizarSaldoCuentaUseCase.actualizarSaldo(eq(1L), any(Saldo.class))).thenReturn(cuenta);

        mockMvc.perform(put("/cuentas/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "total": 180000
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.dniCliente").value("12345678Z"))
                .andExpect(jsonPath("$.tipoCuenta").value("PREMIUM"))
                .andExpect(jsonPath("$.total").value(180000));
    }
}
