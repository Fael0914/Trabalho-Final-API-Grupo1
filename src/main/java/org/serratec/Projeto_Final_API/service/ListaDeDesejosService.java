package org.serratec.Projeto_Final_API.service;



import java.util.List;

import org.serratec.Projeto_Final_API.domain.ListaDeDesejos;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.repository.ListaDeDesejosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ListaDeDesejosService {

    @Autowired
    private ListaDeDesejosRepository listaDeDesejosRepository;

    // Retorna todos os produtos de uma lista específica
    public List<Produto> pesquisaPorProdutoNaListaDeDesejos(long idListaDeDesejo) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idListaDeDesejo)
                .orElseThrow(() -> new RuntimeException("Lista de desejos não encontrada"));

        return lista.getProdutos();
    }

    // Retorna produtos filtrados por nome dentro de uma lista
    public List<Produto> pesquisaPorIdDeProdutoNaListaDeDesejos(long idListaDeDesejo, String nome) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idListaDeDesejo)
                .orElseThrow(() -> new RuntimeException("Lista de desejos não encontrada"));

        return lista.getProdutos().stream()
                .filter(p -> p.getNome().toLowerCase().contains(nome.toLowerCase()))
                .toList();
    }

    // Remove produto da lista de desejos
    public String removeProdutoListaDeDesejo(long idProduto, long idListaDeDesejo) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idListaDeDesejo)
                .orElseThrow(() -> new RuntimeException("Lista de desejos não encontrada"));

        boolean removed = lista.getProdutos().removeIf(p -> p.getId() == idProduto);
        listaDeDesejosRepository.save(lista);

        return removed ? "Produto removido com sucesso" : "Produto não encontrado na lista";
    }
}
