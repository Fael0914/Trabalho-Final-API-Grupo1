package org.serratec.Projeto_Final_API.repository;

import java.util.Optional;

import org.serratec.Projeto_Final_API.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long>{
	
	boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
	
}
