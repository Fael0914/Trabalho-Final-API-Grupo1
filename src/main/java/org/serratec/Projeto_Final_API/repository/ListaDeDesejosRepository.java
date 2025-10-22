package org.serratec.Projeto_Final_API.repository;

import java.util.List;

import org.serratec.Projeto_Final_API.domain.ListaDeDesejos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ListaDeDesejosRepository extends JpaRepository<ListaDeDesejos, Long> {
	
	

}