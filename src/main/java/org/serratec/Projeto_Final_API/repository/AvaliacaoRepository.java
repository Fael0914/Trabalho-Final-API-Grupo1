package org.serratec.Projeto_Final_API.repository;

import org.serratec.Projeto_Final_API.domain.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {

    Optional<Avaliacao> findByClienteIdAndProdutoId(Long clienteId, Long produtoId);
}