package org.serratec.Projeto_Final_API.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.ListaDeDesejos;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.dto.ListaDeDesejosDTO;
import org.serratec.Projeto_Final_API.dto.ListaDeDesejosResponseDTO;
import org.serratec.Projeto_Final_API.dto.ProdutoResponseDTO;
import org.serratec.Projeto_Final_API.dto.ProdutoResumoDTO;
import org.serratec.Projeto_Final_API.repository.ClienteRepository;
import org.serratec.Projeto_Final_API.repository.ListaDeDesejosRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository; // Adicionado
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Adicionado
import org.springframework.web.server.ResponseStatusException;

@Service
public class ListaDeDesejosService {

    @Autowired
    private ListaDeDesejosRepository listaDeDesejosRepository;
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @Autowired // NOVO: Injeção do ProdutoRepository
    private ProdutoRepository produtoRepository; 

    // Retorna todos os produtos de uma lista específica
    public List<ProdutoResumoDTO> pesquisaPorProdutoNaListaDeDesejos(long idLista) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idLista)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Lista de desejos não encontrada"));
        
        return lista.getProdutos().stream()
        		.map(ProdutoResumoDTO::new)
        		.collect(Collectors.toList());
    }

    public List<ProdutoResumoDTO> pesquisaPorIdDeProdutoNaListaDeDesejos(long idLista, String nome) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idLista)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Lista de desejos não encontrada"));

        String termo = (nome == null ? "" : nome.toLowerCase().trim());

        return lista.getProdutos().stream()
                .filter(p -> p.getNome() != null && p.getNome().toLowerCase().contains(termo))
                .map(ProdutoResumoDTO::new)
                .collect(Collectors.toList());
    }

    

    // Remove produto da lista de desejos
    @Transactional
    public String removeProdutoListaDeDesejo(long idProduto, long idLista) {
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idLista)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Lista de desejos não encontrada"));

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

   
    @Transactional
    public ListaDeDesejos adicionaProdutoNaLista(Long idLista, Long idProduto) {
        
        // 1. Busca a Lista de Desejos
        ListaDeDesejos lista = listaDeDesejosRepository.findById(idLista)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Lista de desejos não encontrada com ID: " + idLista));

        // 2. Busca o Produto
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Produto não encontrado com ID: " + idProduto));

        // 3. Verifica se o produto já está na lista
        if (lista.getProdutos().stream().anyMatch(p -> p.getId().equals(idProduto))) {
             throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Produto ID " + idProduto + " já está na lista ID " + idLista);
        }

        lista.getProdutos().add(produto);

        
        // 5. Salva a lista (e atualiza a tabela de junção automaticamente)
        return listaDeDesejosRepository.save(lista);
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

      
        lista.getProdutos().forEach(produto -> produto.getListasDeDesejos().remove(lista));

     
        lista.getProdutos().clear();       

     
        listaDeDesejosRepository.delete(lista);
    }
    

    public ListaDeDesejosResponseDTO toResponseDTO(ListaDeDesejos lista) {
        return new ListaDeDesejosResponseDTO(lista);
    }

    

	public List<ListaDeDesejosResponseDTO> findAll() {
		
		return listaDeDesejosRepository.findAll().stream()
                .map(ListaDeDesejosResponseDTO::new)
                .collect(Collectors.toList());
	}

        
    }
    

