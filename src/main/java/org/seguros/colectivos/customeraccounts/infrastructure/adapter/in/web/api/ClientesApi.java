package org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.api;

import org.seguros.colectivos.customeraccounts.infrastructure.adapter.in.web.dto.ClienteResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping
public interface ClientesApi {

    @GetMapping("/clientes")
    ResponseEntity<List<ClienteResponse>> getAllClientes();
}
