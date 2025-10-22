package org.serratec.Projeto_Final_API.dto;

import org.serratec.Projeto_Final_API.domain.Produto;

// DTO para exibir dados do produto, incluindo a categoria [cite: 14]
public class ProdutoResponseDTO {
    private Long id;
    private String nome;
    private String descricao;
    private Double preco;
    private CategoriaResponseDTO categoria; // Exibe o objeto Categoria
    private String url;


    // Construtor que facilita o mapeamento da Entidade para o DTO
    public ProdutoResponseDTO(Produto produto) {
        this.id = produto.getId();
        this.nome = produto.getNome();
        this.descricao = produto.getDescricao();
        this.preco = produto.getPreco();
        if (produto.getCategoria() != null) {
            this.categoria = new CategoriaResponseDTO(
                    produto.getCategoria().getId(),
                    produto.getCategoria().getNome()
            );
        }
        
    }
    public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public ProdutoResponseDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public CategoriaResponseDTO getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaResponseDTO categoria) {
        this.categoria = categoria;
    }
}