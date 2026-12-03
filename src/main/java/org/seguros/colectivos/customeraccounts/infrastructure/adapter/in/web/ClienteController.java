package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web;

import lombok.RequiredArgsConstructor;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientePorDniUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientesConCuentaSuperiorAUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientesMayoresDeEdadUseCase;
import org.seguros.colectivos.customeraccounts.domain.port.in.ObtenerClientesUseCase;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.api.ClientesApi;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto.ClienteResponse;
import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.mapper.ClienteWebMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ClienteController implements ClientesApi {

    private final ObtenerClientesUseCase obtenerClientesUseCase;
    private final ObtenerClientesMayoresDeEdadUseCase obtenerClientesMayoresDeEdadUseCase;
    private final ObtenerClientesConCuentaSuperiorAUseCase obtenerClientesConCuentaSuperiorAUseCase;
    private final ClienteWebMapper clienteWebMapper;
    private final ObtenerClientePorDniUseCase obtenerClientePorDniUseCase;

    @Override
    public ResponseEntity<List<ClienteResponse>> getAllClientes() {
        List<ClienteResponse> response = obtenerClientesUseCase.obtenerTodos().stream()
                .map(clienteWebMapper::toResponse)
                .toList();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<ClienteResponse> getClienteByDni(String dni) {
        return ResponseEntity.ok(clienteWebMapper.toResponse(obtenerClientePorDniUseCase.obtenerPorDni(Dni.of(dni))));
    }

    @Override
    public ResponseEntity<List<ClienteResponse>> getClientesConCuentaSuperiorA(Double cantidad) {
        List<ClienteResponse> response = obtenerClientesConCuentaSuperiorAUseCase
                .obtenerConCuentaSuperiorA(cantidad).stream()
                .map(clienteWebMapper::toResponse)
                .toList();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<List<ClienteResponse>> getClientesMayoresDeEdad() {
        List<ClienteResponse> response = obtenerClientesMayoresDeEdadUseCase.obtenerMayoresDeEdad().stream()
                .map(clienteWebMapper::toResponse)
                .toList();
        return ResponseEntity.ok(response);
    }
}
