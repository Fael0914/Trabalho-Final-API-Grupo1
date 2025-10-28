package org.serratec.Projeto_Final_API.controller;

import jakarta.validation.Valid;
import org.serratec.Projeto_Final_API.dto.AvaliacaoRequestDTO;
import org.serratec.Projeto_Final_API.dto.AvaliacaoResponseDTO;
import org.serratec.Projeto_Final_API.service.AvaliacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/avaliacoes")
public class AvaliacaoController {

    @Autowired
    private AvaliacaoService avaliacaoService;


    @GetMapping
    public ResponseEntity<List<AvaliacaoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(avaliacaoService.listarTodos());
    }


    @GetMapping("/{id}")
    public ResponseEntity<AvaliacaoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(avaliacaoService.buscarPorId(id));
    }


    @PostMapping
    public ResponseEntity<AvaliacaoResponseDTO> criar(@Valid @RequestBody AvaliacaoRequestDTO dto) {
        AvaliacaoResponseDTO avaliacaoSalva = avaliacaoService.criar(dto);

        return ResponseEntity.ok(avaliacaoSalva);
    }


    @PutMapping("/{id}")
    public ResponseEntity<AvaliacaoResponseDTO> editar(@PathVariable Long id, @Valid @RequestBody AvaliacaoRequestDTO dto) {
        AvaliacaoResponseDTO avaliacaoAtualizada = avaliacaoService.editar(id, dto);
        return ResponseEntity.ok(avaliacaoAtualizada);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id, @RequestParam(required = true) Long idCliente) {
        avaliacaoService.deletar(id, idCliente);
        return ResponseEntity.noContent().build();
    }
}