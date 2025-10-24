package org.serratec.Projeto_Final_API.service;



import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.ListaDeDesejos;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.dto.ListaDeDesejosDTO;
import org.serratec.Projeto_Final_API.repository.ClienteRepository;
import org.serratec.Projeto_Final_API.repository.ListaDeDesejosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ListaDeDesejosService {

    @Autowired
    private ListaDeDesejosRepository listaDeDesejosRepository;
    @Autowired
    private ClienteRepository clienteRepository;

    // Retorna todos os produtos de uma lista específica
    public List<Produto> pesquisaPorProdutoNaListaDeDesejos(long idLista) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idLista)
                .orElseThrow(() -> new RuntimeException("Lista de desejos não encontrada"));
        return lista.getProdutos();
    }

    // Retorna produtos filtrados por nome dentro de uma lista
    public List<Produto> pesquisaPorIdDeProdutoNaListaDeDesejos(long idLista, String nome) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idLista)
                .orElseThrow(() -> new RuntimeException("Lista de desejos não encontrada"));

        if (nome == null || nome.isBlank()) {
            // Se o nome for vazio, retorna todos os produtos (pode ajustar conforme necessidade)
            return lista.getProdutos();
        }

        String termo = nome.toLowerCase().trim();

        return lista.getProdutos().stream()
                .filter(p -> p.getNome() != null && p.getNome().toLowerCase().contains(termo))
                .collect(Collectors.toList());
    }

    // Remove produto da lista de desejos
    public String removeProdutoListaDeDesejo(long idProduto, long idLista) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idLista)
                .orElseThrow(() -> new RuntimeException("Lista de desejos não encontrada"));

        boolean removed = lista.getProdutos().removeIf(p -> {
            // comparar IDs com equals para evitar problemas com tipos primitivos/Long
            if (p.getId() == null) return false;
            return p.getId().longValue() == idProduto;
        });

        if (removed) {
            listaDeDesejosRepository.save(lista);
            return "Produto removido com sucesso";
        } else {
            return "Produto não encontrado na lista";
        }
    }

public ListaDeDesejos salvarLista(ListaDeDesejosDTO listaDto) {
        
      
        Cliente cliente = clienteRepository.findById(listaDto.getClienteId())
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Cliente não encontrado com o ID: " + listaDto.getClienteId()));
        
      
        ListaDeDesejos novaLista = new ListaDeDesejos();
        novaLista.setNome(listaDto.getNome());
        novaLista.setCliente(cliente); 
        
       
        return listaDeDesejosRepository.save(novaLista);
}

public void deletarListaPorId(Long id) {
    Optional<ListaDeDesejos> listaOpt = listaDeDesejosRepository.findById(id);

    if (listaOpt.isEmpty()) {
        throw new RuntimeException("Lista de desejos não encontrada.");
    }

    ListaDeDesejos lista = listaOpt.get();

    // Remove a lista das associações com os produtos
    lista.getProdutos().forEach(produto -> produto.getListasDeDesejos().remove(lista));

    // Limpa a lista de produtos da lista de desejos
    lista.getProdutos().clear();

    // Remove referência no cliente, se houver
    if (lista.getCliente() != null) {
        lista.getCliente().setListaDeDesejos(null);
        lista.setCliente(null);
    }

    // Agora é seguro deletar
    listaDeDesejosRepository.delete(lista);
}

	
}
