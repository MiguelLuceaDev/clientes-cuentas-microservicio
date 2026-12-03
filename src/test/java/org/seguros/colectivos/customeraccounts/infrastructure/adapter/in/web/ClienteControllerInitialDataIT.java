package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web;

import org.junit.jupiter.api.Test;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.CuentaBancariaEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.TipoCuentaEntity;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository.ClienteJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class ClienteControllerInitialDataIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ClienteJpaRepository clienteJpaRepository;

    @Test
    void getAllClientesDevuelveCincoClientesIniciales() throws Exception {
        clienteJpaRepository.saveAll(List.of(
                crearCliente("00000000T", "Ana", LocalDate.of(1990, 1, 1), TipoCuentaEntity.NORMAL, "1000.00"),
                crearCliente("00000001R", "Luis", LocalDate.of(1985, 2, 2), TipoCuentaEntity.PREMIUM, "2000.00"),
                crearCliente("00000002W", "Marta", LocalDate.of(1992, 3, 3), TipoCuentaEntity.JUNIOR, "300.00"),
                crearCliente("00000003A", "Carlos", LocalDate.of(1978, 4, 4), TipoCuentaEntity.NORMAL, "4000.00"),
                crearCliente("00000004G", "Elena", LocalDate.of(2000, 5, 5), TipoCuentaEntity.PREMIUM, "5000.00")
        ));

        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(5))
                .andExpect(jsonPath("$[0].dni").exists())
                .andExpect(jsonPath("$[0].cuentas[0].tipoCuenta").exists());
    }

    private ClienteEntity crearCliente(String dni, String nombre, LocalDate fechaNacimiento,
                                       TipoCuentaEntity tipoCuenta, String total) {
        ClienteEntity cliente = new ClienteEntity(dni, nombre, "Apellido1", "Apellido2", fechaNacimiento);
        CuentaBancariaEntity cuenta = new CuentaBancariaEntity(null, cliente, tipoCuenta, new BigDecimal(total));
        cliente.getCuentas().add(cuenta);
        return cliente;
    }
}
