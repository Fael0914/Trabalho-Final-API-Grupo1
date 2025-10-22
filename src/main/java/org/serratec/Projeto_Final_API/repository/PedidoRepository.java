package org.serratec.Projeto_Final_API.repository;

import org.serratec.Projeto_Final_API.domain.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido,Long> {

}
