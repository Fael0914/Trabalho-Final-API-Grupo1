package org.serratec.Projeto_Final_API.controller;

import jakarta.validation.Valid;
import org.serratec.Projeto_Final_API.domain.CupomPedido;
import org.serratec.Projeto_Final_API.service.CupomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cupom")
public class CupomController {

    @Autowired
    private CupomService cupomService;

    @GetMapping
    public ResponseEntity<List<CupomPedido>> listarTodos() {
        return ResponseEntity.ok(cupomService.ListarTodos());
    }

    @PostMapping
    public ResponseEntity<CupomPedido> inserirCupom(@Valid @RequestBody CupomPedido cupomPedido) {
        return ResponseEntity.ok(cupomService.InserirCupom(cupomPedido));
    }
}
