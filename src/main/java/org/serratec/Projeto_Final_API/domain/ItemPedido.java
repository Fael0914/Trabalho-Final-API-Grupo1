package org.serratec.Projeto_Final_API.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class ItemPedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	// mtos itens podem estar em um unico pedido
	@ManyToOne
	private Pedido pedido;

	// mtos itens podem estar relacionados a um produto igual
	@ManyToOne
	private Produto produto;

	@Column(nullable = false)
	private Integer quantidade;

	@Column(name = "valor_venda", nullable = false)
	private Double valorVenda;

	private BigDecimal desconto;

	public BigDecimal getSubtotal() {
		BigDecimal valor = valorVenda != null ? BigDecimal.valueOf(valorVenda) : BigDecimal.ZERO;
		int qtd = quantidade != null ? quantidade : 0;
		BigDecimal desc = desconto != null ? desconto : BigDecimal.ZERO;

		return valor.multiply(BigDecimal.valueOf(qtd)).subtract(desc);
	}
	

	public ItemPedido() {
	}

	public Long getId() {
		return id;
	}

	public Produto getProduto() {
		return produto;
	}

	public Pedido getPedido() {
		return pedido;
	}

	public void setPedido(Pedido pedido) {
		this.pedido = pedido;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}

	public Double getValorVenda() {
		return valorVenda;
	}

	public void setValorVenda(Double valorVenda) {
		this.valorVenda = valorVenda;
	}

	public BigDecimal getDesconto() {
		return desconto;
	}

	public void setDesconto(BigDecimal desconto) {
		this.desconto = desconto;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}

}
