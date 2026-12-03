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
        ClienteEntity juan = crearCliente("11111111A", "Juan", "Pérez", "López", LocalDate.of(1959, 9, 12));
        addCuenta(juan, TipoCuentaEntity.PREMIUM, "150000");
        addCuenta(juan, TipoCuentaEntity.NORMAL, "20000");

        ClienteEntity raul = crearCliente("22222222B", "Raúl", "Canales", "Rodríguez", LocalDate.of(1985, 3, 1));
        addCuenta(raul, TipoCuentaEntity.NORMAL, "50000");
        addCuenta(raul, TipoCuentaEntity.JUNIOR, "300");

        ClienteEntity elena = crearCliente("33333333C", "Elena", "Ruiz", "Herrera", LocalDate.of(2010, 5, 10));
        addCuenta(elena, TipoCuentaEntity.JUNIOR, "300");

        ClienteEntity raquel = crearCliente("44444444D", "Raquel", "Ruiz", "Herrera", LocalDate.of(2002, 6, 21));
        addCuenta(raquel, TipoCuentaEntity.NORMAL, "75000");

        ClienteEntity maria = crearCliente("55555555E", "María", "Sánchez", "Torres", LocalDate.of(1999, 8, 8));
        addCuenta(maria, TipoCuentaEntity.PREMIUM, "120000");

        clienteJpaRepository.saveAll(List.of(juan, raul, elena, raquel, maria));

        mockMvc.perform(get("/clientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(5))
                .andExpect(jsonPath("$[?(@.dni=='11111111A')].cuentas.length()").value(2))
                .andExpect(jsonPath("$[?(@.dni=='22222222B')].nombre").value("Raúl"))
                .andExpect(jsonPath("$[?(@.dni=='55555555E')].cuentas[0].tipoCuenta").value("PREMIUM"));
    }

    private ClienteEntity crearCliente(String dni, String nombre, String apellido1, String apellido2, LocalDate fechaNacimiento) {
        return new ClienteEntity(dni, nombre, apellido1, apellido2, fechaNacimiento);
    }

    private void addCuenta(ClienteEntity cliente, TipoCuentaEntity tipoCuenta, String total) {
        CuentaBancariaEntity cuenta = new CuentaBancariaEntity(null, cliente, tipoCuenta, new BigDecimal(total));
        cliente.getCuentas().add(cuenta);
    }
}
