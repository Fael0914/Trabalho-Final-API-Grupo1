package org.serratec.Projeto_Final_API.service;

import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.Fidelidade;
import org.serratec.Projeto_Final_API.repository.ClienteRepository;
import org.serratec.Projeto_Final_API.repository.FidelidadeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FidelidadeService {

    @Autowired
    private FidelidadeRepository fidelidadeRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public Fidelidade criarPrograma(Long clienteId) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
        Fidelidade fidelidade = new Fidelidade(cliente);
        return fidelidadeRepository.save(fidelidade);
    }

    public Fidelidade adicionarPontos(Long clienteId, Integer valorPedido) {
        Fidelidade fidelidade = fidelidadeRepository.findByClienteId(clienteId)
                .orElseThrow(() -> new RuntimeException("Programa de fidelidade não encontrado para este cliente."));
        fidelidade.adicionarPontos(valorPedido);
        return fidelidadeRepository.save(fidelidade);
    }

    public Fidelidade resgatarPontos(Long clienteId, Integer pontos) {
        Fidelidade fidelidade = fidelidadeRepository.findByClienteId(clienteId)
                .orElseThrow(() -> new RuntimeException("Programa de fidelidade não encontrado."));
        fidelidade.resgatarPontos(pontos);
        return fidelidadeRepository.save(fidelidade);
    }

    public Fidelidade consultar(Long clienteId) {
        return fidelidadeRepository.findByClienteId(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente sem programa de fidelidade."));
    }
}
