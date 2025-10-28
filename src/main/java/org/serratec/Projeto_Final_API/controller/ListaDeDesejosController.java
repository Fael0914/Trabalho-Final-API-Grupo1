package org.serratec.Projeto_Final_API.controller;

import java.util.List;

import org.serratec.Projeto_Final_API.domain.ListaDeDesejos;
import org.serratec.Projeto_Final_API.dto.ListaDeDesejosDTO;
import org.serratec.Projeto_Final_API.dto.ListaDeDesejosResponseDTO;
import org.serratec.Projeto_Final_API.repository.ListaDeDesejosRepository;
import org.serratec.Projeto_Final_API.service.ListaDeDesejosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException; // Import necessário

import jakarta.validation.Valid;

@RestController
@RequestMapping("/listadesejos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ListaDeDesejosController {

    @Autowired
    private ListaDeDesejosRepository repository;

    @Autowired
    private ListaDeDesejosService service;

    // --- MÉTODOS CRUD BÁSICOS ---

    //  Listar todas as listas
    @GetMapping
    public ResponseEntity<List<ListaDeDesejosResponseDTO>> listarTodas() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ListaDeDesejosResponseDTO> buscarPorId(@PathVariable long id) {
        return repository.findById(id)
                .map(lista -> ResponseEntity.ok(service.toResponseDTO(lista)))
                .orElse(ResponseEntity.notFound().build());
    }


    //  Criar nova lista de desejos
    @PostMapping
    public ResponseEntity<ListaDeDesejosResponseDTO> criar(@Valid @RequestBody ListaDeDesejosDTO listaDto) {
        ListaDeDesejos listaSalva = service.salvarLista(listaDto); 
        return ResponseEntity.status(HttpStatus.CREATED).body(service.toResponseDTO(listaSalva));
    }

    

    // Atualizar uma lista existente
    @PutMapping("/{id}")
    public ResponseEntity<ListaDeDesejos> atualizar(@PathVariable long id, @RequestBody ListaDeDesejos listaAtualizada) {
        return repository.findById(id)
                .map(lista -> {
                    lista.setNome(listaAtualizada.getNome());
                    lista.setCliente(listaAtualizada.getCliente());
                    lista.setProdutos(listaAtualizada.getProdutos());
                    ListaDeDesejos atualizada = repository.save(lista);
                    return ResponseEntity.ok(atualizada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    //  Deletar lista por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable long id) {
        try {
            service.deletarListaPorId(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            // Em APIs REST, é melhor lançar a exceção de forma estruturada (ResponseStatusException)
            // ou mapear para um erro 404
            return ResponseEntity.notFound().build();
        }
    }

    // --- MÉTODOS DE PRODUTOS NA LISTA ---

    //  Listar todos os produtos de uma lista
    @GetMapping("/{idLista}/produtos")
    public ResponseEntity<Object> listarProdutos(@PathVariable long idLista) {
        // O Service já lança 404 se a lista não for encontrada
        return ResponseEntity.ok(service.pesquisaPorProdutoNaListaDeDesejos(idLista));
    }

    //  Buscar produtos pelo nome dentro de uma lista
    @GetMapping("/{idLista}/produtos/nome/{nome}")
    public ResponseEntity<Object> buscarProdutoPorNome(@PathVariable long idLista, @PathVariable String nome) {
        // O Service já lança 404 se a lista não for encontrada
        return ResponseEntity.ok(service.pesquisaPorIdDeProdutoNaListaDeDesejos(idLista, nome));
    }
    
    //  Adiciona produto na lista
    /**
     * Adiciona um produto específico (idProduto) a uma lista de desejos (idLista).
     * @param idLista ID da lista de desejos.
     * @param idProduto ID do produto a ser adicionado.
     * @return A lista de desejos atualizada.
     */
    @PostMapping("/{idLista}/produtos/{idProduto}")
    public ResponseEntity<ListaDeDesejos> adicionarProduto(
            @PathVariable Long idLista,
            @PathVariable Long idProduto) {
        
        try {
            ListaDeDesejos listaAtualizada = service.adicionaProdutoNaLista(idLista, idProduto);
            return ResponseEntity.ok(listaAtualizada);
        } catch (ResponseStatusException e) {
             // Captura exceções 404 (lista ou produto não encontrados) e 409 (produto já na lista)
            throw e; 
        }
    }


    //  Remover produto de uma lista de desejos
    @DeleteMapping("/{idLista}/produtos/{idProduto}")
    public ResponseEntity<Object> removerProduto(@PathVariable long idLista, @PathVariable long idProduto) {
        return ResponseEntity.ok(service.removeProdutoListaDeDesejo(idProduto, idLista));
    }
}