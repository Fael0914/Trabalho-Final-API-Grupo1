package org.serratec.Projeto_Final_API.repository;

import org.serratec.Projeto_Final_API.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long>{
	
	boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}
