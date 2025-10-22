package org.serratec.Projeto_Final_API.repository;

import org.serratec.Projeto_Final_API.domain.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
