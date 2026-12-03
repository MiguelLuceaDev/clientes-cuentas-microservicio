package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web;

import lombok.RequiredArgsConstructor;
import org.seguros.colectivos.customeraccounts.domain.model.CuentaBancaria;
import org.seguros.colectivos.customeraccounts.domain.model.TipoCuenta;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Saldo;
import org.seguros.colectivos.customeraccounts.domain.port.in.CrearCuentaUseCase;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.api.CuentasApi;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto.CreateCuentaRequest;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto.CuentaBancariaResponse;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.mapper.ClienteWebMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequiredArgsConstructor
public class CuentasController implements CuentasApi {

    private final CrearCuentaUseCase crearCuentaUseCase;
    private final ClienteWebMapper clienteWebMapper;

    @Override
    public ResponseEntity<CuentaBancariaResponse> createCuenta(CreateCuentaRequest createCuentaRequest) {
        CuentaBancaria cuenta = crearCuentaUseCase.crear(
                Dni.of(createCuentaRequest.getDniCliente()),
                TipoCuenta.valueOf(createCuentaRequest.getTipoCuenta().trim().toUpperCase()),
                Saldo.of(BigDecimal.valueOf(createCuentaRequest.getTotal()))
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteWebMapper.toResponse(cuenta));
    }
}
