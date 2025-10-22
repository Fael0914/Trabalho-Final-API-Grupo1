package org.serratec.Projeto_Final_API.controller;

import jakarta.validation.Valid;
import org.serratec.Projeto_Final_API.dto.ProdutoRequestDTO;
import org.serratec.Projeto_Final_API.dto.ProdutoResponseDTO;
import org.serratec.Projeto_Final_API.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(produtoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> listarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<ProdutoResponseDTO> salvar(@RequestBody @Valid ProdutoRequestDTO produtoRequestDTO) {
        // Se a validação falhar, o @ControllerAdvice tratará o erro
        // e este código nem será executado.
        ProdutoResponseDTO produtoSalvo = produtoService.salvar(produtoRequestDTO);
        return ResponseEntity.ok(produtoSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> editar(@PathVariable Long id, @RequestBody @Valid ProdutoRequestDTO produtoRequestDTO) {
        return ResponseEntity.ok(produtoService.editar(id, produtoRequestDTO));
    }
}