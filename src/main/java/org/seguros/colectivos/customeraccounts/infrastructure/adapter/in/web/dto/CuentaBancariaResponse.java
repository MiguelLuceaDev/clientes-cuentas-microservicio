package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CuentaBancariaResponse {

    private Long id;
    private String dniCliente;
    private String tipoCuenta;
    private BigDecimal total;
}
