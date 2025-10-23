package org.serratec.Projeto_Final_API.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JsonBackReference
    private Pedido pedido;

    @ManyToOne
    private Produto produto;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(name = "valor_venda", nullable = false)
    private Double valorVenda;

    private BigDecimal desconto = BigDecimal.ZERO;

    public BigDecimal getSubtotal() {
        BigDecimal valor = valorVenda != null ? BigDecimal.valueOf(valorVenda) : BigDecimal.ZERO;
        BigDecimal desc = desconto != null ? desconto : BigDecimal.ZERO;
        int qtd = quantidade != null ? quantidade : 0;

        return valor.multiply(BigDecimal.valueOf(qtd)).subtract(desc);
    }

    public ItemPedido() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public Double getValorVenda() { return valorVenda; }
    public void setValorVenda(Double valorVenda) { this.valorVenda = valorVenda; }

    public BigDecimal getDesconto() { return desconto; }
    public void setDesconto(BigDecimal desconto) { this.desconto = desconto; }
}