package org.serratec.Projeto_Final_API.dto;


import org.serratec.Projeto_Final_API.domain.Produto;

public class ProdutoResumoDTO {

    private Long idProduto;
    private String nomeProduto;
    private Double preco;
    private String url;

    public ProdutoResumoDTO() {}

    public ProdutoResumoDTO(Produto produto) {
        this.idProduto = produto.getId();
        this.nomeProduto = produto.getNome();
        this.preco = produto.getPreco();
        this.url = produto.getUrl();
    }

    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}
}
