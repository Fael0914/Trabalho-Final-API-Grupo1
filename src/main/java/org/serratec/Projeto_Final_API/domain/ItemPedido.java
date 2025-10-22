package org.serratec.Projeto_Final_API.domain;

import jakarta.persistence.*;
import org.serratec.Projeto_Final_API.domain.Pedido;

import java.math.BigDecimal;

public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Pedido pedido;

    @ManyToOne
    private Produto produto;

    private Integer quantidade;

    @Column(name = "valor_venda")
    private BigDecimal valorVenda;

    private BigDecimal desconto;

    public ItemPedido() {
    }

    public Long getId() {
        return id;
    }

    public Produto getProduto() {
        return produto;
    }


}
