package org.seguros.colectivos.customeraccounts.domain.port.in;

import org.seguros.colectivos.customeraccounts.domain.model.Cliente;

import java.math.BigDecimal;
import java.util.List;

public interface ObtenerClientesConCuentaSuperiorAUseCase {

    List<Cliente> obtenerConCuentaSuperiorA(BigDecimal cantidad);
}
