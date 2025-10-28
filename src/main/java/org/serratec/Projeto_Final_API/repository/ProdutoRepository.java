package org.serratec.Projeto_Final_API.repository;

import org.serratec.Projeto_Final_API.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto,Long> {
	boolean existsByCategoriaId(Long categoriaId);
}
