package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ClienteControllerInitialDataIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllClientesDevuelveCincoClientesIniciales() throws Exception {
        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(5))
                .andExpect(jsonPath("$[?(@.dni=='11111111A')].nombre").value("Juan"))
                .andExpect(jsonPath("$[?(@.dni=='11111111A')].fechaNacimiento").value("12/09/1959"))
                .andExpect(jsonPath("$[?(@.dni=='11111111A')].cuentas.length()").value(2))
                .andExpect(jsonPath("$[?(@.dni=='55555555E')].cuentas[0].tipoCuenta").value("PREMIUM"));
    }
}
