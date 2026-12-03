package org.seguros.colectivos.customeraccounts.domain.port.in;

import org.seguros.colectivos.customeraccounts.domain.model.Cliente;
import org.seguros.colectivos.customeraccounts.domain.model.vo.Dni;

public interface ObtenerClientePorDniUseCase {

    Cliente obtenerPorDni(Dni dni);
}
