package org.formation.repository;

import org.formation.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    long countByAdvisorId(Long advisorId);
}
