package org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.repository;

import org.seguros.colectivos.customeraccounts.infrastructure.adapter.out.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ClienteJpaRepository extends JpaRepository<ClienteEntity, String> {

    @EntityGraph(attributePaths = "cuentas")
    @Query("SELECT c FROM ClienteEntity c")
    List<ClienteEntity> findAllWithCuentas();

    @EntityGraph(attributePaths = "cuentas")
    @Query("SELECT c FROM ClienteEntity c WHERE c.dni = :dni")
    Optional<ClienteEntity> findByDniWithCuentas(String dni);
}
