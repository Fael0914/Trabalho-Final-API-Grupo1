package org.serratec.Projeto_Final_API.domain;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull; 

@Entity
@Table(name = "produto")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    // COMBINAÇÃO DAS ALTERAÇÕES
    // A anotação @NotBlank foi adicionada pela outra branch
    @NotBlank(message = "Descriçao não pode ser vazio")
    private String descricao;

    // Ambas as branches tinham 'preco', mas a outra branch adicionou @NotNull
    @NotNull(message = "O preço é obrigatório.")
    private Double preco;

    // O campo 'quantidade' foi renomeado para 'quantidadeEstoque' com anotações
    @Column(nullable = false)
    private Integer quantidadeEstoque = 0;
    
    // O campo 'url' foi adicionado pela outra branch
    @Column
    private String url;

    // As duas branches tinham 'categoria', mas a outra branch usou uma anotação mais completa
    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    @JsonIgnoreProperties("produtos")
    private Categoria categoria;
    
    
    // FIM DA COMBINAÇÃO DAS ALTERAÇÕES
    

    @OneToOne(mappedBy = "produto", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("produto")
    private Foto foto;
    
    @ManyToMany(mappedBy = "produtos")
    private List<ListaDeDesejos> listasDeDesejos = new ArrayList<>();

    // Getters e Setters
    public Long getId() {
        return id;
    }
    public Categoria getCategoria() {
        return categoria;
    }
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    public Foto getFoto() {
        return foto;
    }
    public void setFoto(Foto foto) {
        this.foto = foto;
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
    public List<ListaDeDesejos> getListasDeDesejos() {
        return listasDeDesejos;
    }
    public void setListasDeDesejos(List<ListaDeDesejos> listasDeDesejos) {
        this.listasDeDesejos = listasDeDesejos;
    }
    
    // GETTER E SETTER DA QUANTIDADE MUDARAM
	public Integer getQuantidadeEstoque() {
		return quantidadeEstoque;
	}
	public void setQuantidadeEstoque(Integer quantidadeEstoque) {
		this.quantidadeEstoque = quantidadeEstoque;
	}

    // GETTER E SETTER DA URL ADICIONADOS
    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }

}