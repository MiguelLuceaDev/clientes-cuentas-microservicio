package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository;

import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, String> {

    @EntityGraph(attributePaths = "cuentas")
    @Query("SELECT c FROM ClienteEntity c")
    List<ClienteEntity> findAllWithCuentas();
}
