package org.serratec.Projeto_Final_API.repository;

import org.serratec.Projeto_Final_API.domain.Fidelidade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FidelidadeRepository extends JpaRepository<Fidelidade, Long> {
    Optional<Fidelidade> findByClienteId(Long clienteId);
}
