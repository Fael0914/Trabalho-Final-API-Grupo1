package org.serratec.Projeto_Final_API.controller;

import java.util.List;

import org.serratec.Projeto_Final_API.domain.ListaDeDesejos;
import org.serratec.Projeto_Final_API.dto.ListaDeDesejosDTO;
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

import jakarta.validation.Valid;

@RestController
@RequestMapping("/listadesejos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ListaDeDesejosController {

    @Autowired
    private ListaDeDesejosRepository repository;

    @Autowired
    private ListaDeDesejosService service;

    // 🔹 Listar todas as listas
    @GetMapping
    public ResponseEntity<List<ListaDeDesejos>> listarTodas() {
        return ResponseEntity.ok(repository.findAll());
    }

    // 🔹 Buscar lista por ID
    @GetMapping("/{id}")
    public ResponseEntity<ListaDeDesejos> buscarPorId(@PathVariable long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Criar nova lista de desejos
    
    @PostMapping
    public ResponseEntity<ListaDeDesejos> criar(@Valid @RequestBody ListaDeDesejosDTO listaDto) {
        // Chamamos um novo método no Service que fará a conversão e o save
        ListaDeDesejos listaSalva = service.salvarLista(listaDto); 
        return ResponseEntity.status(HttpStatus.CREATED).body(listaSalva);
    }

    // 🔹 Atualizar uma lista existente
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

    // 🔹 Deletar lista por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable long id) {
        try {
            service.deletarListaPorId(id); // chama o service
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 🔹 Listar todos os produtos de uma lista
    @GetMapping("/{idLista}/produtos")
    public ResponseEntity<Object> listarProdutos(@PathVariable long idLista) {
        return ResponseEntity.ok(service.pesquisaPorProdutoNaListaDeDesejos(idLista));
    }

    // 🔹 Buscar produtos pelo nome dentro de uma lista
    @GetMapping("/{idLista}/produtos/nome/{nome}")
    public ResponseEntity<Object> buscarProdutoPorNome(@PathVariable long idLista, @PathVariable String nome) {
        return ResponseEntity.ok(service.pesquisaPorIdDeProdutoNaListaDeDesejos(idLista, nome));
    }

    // 🔹 Remover produto de uma lista de desejos
    @DeleteMapping("/{idLista}/produtos/{idProduto}")
    public ResponseEntity<Object> removerProduto(@PathVariable long idLista, @PathVariable long idProduto) {
        return ResponseEntity.ok(service.removeProdutoListaDeDesejo(idProduto, idLista));
    }
}
