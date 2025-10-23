package org.serratec.Projeto_Final_API.controller;


import java.util.List;
import java.util.Optional;

import org.serratec.Projeto_Final_API.domain.ListaDeDesejos;
import org.serratec.Projeto_Final_API.domain.Produto;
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

@RestController
@RequestMapping("/listadesejo")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ListaDeDesejosController {
    
    @Autowired
    private ListaDeDesejosRepository repository;
    
    @Autowired
    private ListaDeDesejosService service;
    
    @GetMapping
    public ResponseEntity<Object> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ListaDeDesejos> findById(@PathVariable long id) {
        Optional<ListaDeDesejos> lista = repository.findById(id);
        if (lista.isPresent()) {
            return ResponseEntity.ok(lista.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    
    
    @GetMapping("/listaDeDesejo/{idListaDeDesejo}")
    public ResponseEntity<List<Produto>> findAllProdutos(@PathVariable long idListaDeDesejo) {
        return ResponseEntity.ok(service.pesquisaPorProdutoNaListaDeDesejos(idListaDeDesejo));
    }
    
    @GetMapping("/listaDeDesejo/{idListaDeDesejo}/nome/{nome}")
    public ResponseEntity<List<Produto>> findProdutosPorNome(@PathVariable long idListaDeDesejo, @PathVariable String nome) {
        return ResponseEntity.ok(service.pesquisaPorIdDeProdutoNaListaDeDesejos(idListaDeDesejo, nome));
    }
    
    @PostMapping
    public ResponseEntity<ListaDeDesejos> postListaDeDesejos(@RequestBody ListaDeDesejos listaDeDesejos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(listaDeDesejos));
    }
    
    @PutMapping
    public ResponseEntity<ListaDeDesejos> putListaDeDesejos(@RequestBody ListaDeDesejos listaDeDesejos) {
        return ResponseEntity.ok(repository.save(listaDeDesejos));
    }
    
    @DeleteMapping("/produto/{idProduto}/listaDesejos/{idListaDeDesejo}")
    public ResponseEntity<String> removeProduto(@PathVariable long idProduto, @PathVariable long idListaDeDesejo) {
        return ResponseEntity.ok(service.removeProdutoListaDeDesejo(idProduto, idListaDeDesejo));
    }
    
    @DeleteMapping("/{id}")
    public void deleteListaDeDesejos(@PathVariable long id) {
        repository.deleteById(id);
    }
}
