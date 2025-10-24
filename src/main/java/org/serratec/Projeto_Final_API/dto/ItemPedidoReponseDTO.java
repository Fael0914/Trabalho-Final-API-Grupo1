package org.serratec.Projeto_Final_API.dto;

import java.math.BigDecimal;

import org.serratec.Projeto_Final_API.domain.ItemPedido;

public class ItemPedidoReponseDTO {

	private Long produtoId;
	private String nomeProduto;
	private Integer quantidade;
	private Double valorVenda;
	private double desconto;
	private double subtotal;

	public ItemPedidoReponseDTO(ItemPedido item) {
		super();
		this.produtoId = item.getProduto().getId();
        this.nomeProduto = item.getProduto().getNome();
        this.quantidade = item.getQuantidade();
        this.valorVenda = item.getValorVenda();
        this.desconto = item.getDesconto();
        this.subtotal = item.getSubtotal();
	}

	public Long getProdutoId() {
		return produtoId;
	}

	public void setProdutoId(Long produtoId) {
		this.produtoId = produtoId;
	}

	public String getNomeProduto() {
		return nomeProduto;
	}

	public void setNomeProduto(String nomeProduto) {
		this.nomeProduto = nomeProduto;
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

	public double getDesconto() {
		return desconto;
	}

	public void setDesconto(double desconto) {
		this.desconto = desconto;
	}

	public double getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}

}
