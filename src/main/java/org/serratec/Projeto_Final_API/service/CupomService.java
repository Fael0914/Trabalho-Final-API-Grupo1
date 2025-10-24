package org.serratec.Projeto_Final_API.service;

import org.serratec.Projeto_Final_API.domain.CupomPedido;
import org.serratec.Projeto_Final_API.repository.CupomRepository;
import org.serratec.Projeto_Final_API.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CupomService {

    @Autowired
    private CupomRepository cupomRepository;

    public CupomPedido InserirCupom(CupomPedido cupomPedido) {
        if (cupomPedido.getValor() != 10 && cupomPedido.getValor() != 20 && cupomPedido.getValor() != 50) {
            throw new IllegalArgumentException("O valor do cupom só pode ser 10, 20 ou 50.");
        }
        cupomRepository.save(cupomPedido);
        return cupomPedido;
    }

    public List<CupomPedido> ListarTodos() {
        return cupomRepository.findAll();
    }
}
