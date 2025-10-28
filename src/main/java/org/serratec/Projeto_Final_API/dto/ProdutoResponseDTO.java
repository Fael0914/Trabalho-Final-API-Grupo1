package org.serratec.Projeto_Final_API.dto;

import java.util.List;

import org.serratec.Projeto_Final_API.domain.Foto;
import org.serratec.Projeto_Final_API.domain.Produto;

public class ProdutoResponseDTO {
    private Long id;
    private String nome;
    private String descricao;
    private Double preco;
    private String url;
    private CategoriaResponseDTO categoria;
    private Integer quantidadeEstoque;
    private Foto foto;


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

    

        this.quantidadeEstoque = produto.getQuantidadeEstoque();
        this.url = produto.getUrl();
    }

    public ProdutoResponseDTO() {}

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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public CategoriaResponseDTO getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaResponseDTO categoria) {
        this.categoria = categoria;
    }

    public Integer getQuantidadeEstoque() {
        return quantidadeEstoque;
    }
    public void setQuantidadeEstoque(Integer quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

	public void setIdProduto(Long id2) {
		// TODO Auto-generated method stub
		
	}

	public void setCategoria(Object categoria2) {
	this.categoria = categoria;
		
	}

	public Foto getFoto() {
		return foto;
	}

	public void setFoto(Foto foto) {
		this.foto = foto;
	}

	public List<Produto> getListasDeDesejos() {
		// TODO Auto-generated method stub
		return null;
	}

}