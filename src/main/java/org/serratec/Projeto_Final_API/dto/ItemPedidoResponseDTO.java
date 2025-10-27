package org.serratec.Projeto_Final_API.dto;

import org.serratec.Projeto_Final_API.domain.ItemPedido;
import org.serratec.Projeto_Final_API.domain.Produto;

/**
 * DTO auxiliar para exibir os itens dentro do PedidoResponseDTO.
 */
public class ItemPedidoResponseDTO {

    private String nomeProduto;
    private Integer quantidade;
    private Double valorVenda;
    private Double desconto;
    private Double subtotal;

    public ItemPedidoResponseDTO(ItemPedido item) {
        Produto produto = item.getProduto();
        if (produto != null) {
            this.nomeProduto = produto.getNome();
        }

        this.quantidade = item.getQuantidade();
        this.valorVenda = item.getValorVenda();
        this.desconto = item.getDesconto()!= null ? item.getDesconto() : 0.0;
        this.subtotal = item.getSubtotal();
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

    public Double getDesconto() {
        return desconto;
    }

    public void setDesconto(Double desconto) {
        this.desconto = desconto;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }
}