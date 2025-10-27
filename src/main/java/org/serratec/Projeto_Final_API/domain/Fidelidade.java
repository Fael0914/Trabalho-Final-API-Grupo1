package org.serratec.Projeto_Final_API.domain;

import jakarta.persistence.*;

@Entity
public class Fidelidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    private Integer pontos = 0;

    private String nivel = "Bronze"; // Bronze, Prata, Ouro

    public Fidelidade() {}

    public Fidelidade(Cliente cliente) {
        this.cliente = cliente;
        this.pontos = 0;
        this.nivel = "Bronze";
    }

    // Métodos de negócio
    public void adicionarPontos(Double valorPedido) {
       
    	this.pontos += (int) (valorPedido / 10); // 1 ponto a cada R$10 gastos
        atualizarNivel();
    }

    public void resgatarPontos(Integer pontosUsados) {
        if (this.pontos >= pontosUsados) {
            this.pontos -= pontosUsados;
            atualizarNivel();
        } else {
            throw new IllegalArgumentException("Pontos insuficientes para resgate.");
        }
    }

    private void atualizarNivel() {
        if (pontos >= 500) nivel = "Ouro";
        else if (pontos >= 200) nivel = "Prata";
        else nivel = "Bronze";
    }

    // Getters e Setters
    public Long getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Integer getPontos() { return pontos; }
    public String getNivel() { return nivel; }
}
