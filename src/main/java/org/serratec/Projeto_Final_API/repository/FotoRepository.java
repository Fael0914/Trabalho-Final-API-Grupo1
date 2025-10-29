package org.serratec.Projeto_Final_API.repository;

import java.util.Optional;

import org.serratec.Projeto_Final_API.domain.Foto;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FotoRepository extends JpaRepository<Foto, Long>{

	public Optional<Foto> findByProduto(Produto produto);
    boolean existsByProdutoId(Long produtoId);
    void deleteByProdutoId(Long produtoId);
}
