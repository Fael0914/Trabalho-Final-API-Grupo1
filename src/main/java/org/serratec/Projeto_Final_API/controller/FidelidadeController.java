package org.serratec.Projeto_Final_API.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.serratec.Projeto_Final_API.domain.Fidelidade;
import org.serratec.Projeto_Final_API.service.FidelidadeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Programa de Fidelidade", description = "Gerencia pontos e recompensas dos clientes")
@RestController
@RequestMapping("/api/fidelidade")
public class FidelidadeController {

    @Autowired
    private FidelidadeService fidelidadeService;

    @Operation(summary = "Cria um programa de fidelidade para o cliente")
    @PostMapping("/criar/{clienteId}")
    public Fidelidade criarPrograma(@PathVariable Long clienteId) {
        return fidelidadeService.criarPrograma(clienteId);
    }

    @Operation(summary = "Adiciona pontos com base no valor do pedido")
    @PutMapping("/adicionar/{clienteId}/{valor}")
    public Fidelidade adicionarPontos(@PathVariable Long clienteId, @PathVariable Integer valor) {
        return fidelidadeService.adicionarPontos(clienteId, valor);
    }

    @Operation(summary = "Permite resgatar pontos e atualiza o nível do cliente")
    @PutMapping("/resgatar/{clienteId}/{pontos}")
    public Fidelidade resgatarPontos(@PathVariable Long clienteId, @PathVariable Integer pontos) {
        return fidelidadeService.resgatarPontos(clienteId, pontos);
    }

    @Operation(summary = "Consulta o saldo de pontos e o nível do cliente")
    @GetMapping("/consultar/{clienteId}")
    public Fidelidade consultar(@PathVariable Long clienteId) {
        return fidelidadeService.consultar(clienteId);
    }
}
