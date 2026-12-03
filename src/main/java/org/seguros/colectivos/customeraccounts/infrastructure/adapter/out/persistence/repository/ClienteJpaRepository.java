package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository;

import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, String> {
}
