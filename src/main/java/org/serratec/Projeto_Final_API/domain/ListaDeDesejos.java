package org.serratec.Projeto_Final_API.domain;

import java.util.ArrayList;
import java.util.List;

import org.serratec.Projeto_Final_API.dto.ProdutoResponseDTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "lista_de_desejos")
public class ListaDeDesejos {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    private String nome;
    
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    @JsonIgnoreProperties("listaDeDesejos")
    private Cliente cliente;

    @ManyToMany
    @JoinTable(
        name = "lista_desejos_produtos",
        joinColumns = @JoinColumn(name = "lista_desejos_id"),
        inverseJoinColumns = @JoinColumn(name = "produto_id")
    )
    @JsonIgnoreProperties({"listasDeDesejos", "categoria"})
    private List<Produto> produtos = new ArrayList<>();

    public ListaDeDesejos() {}

    public ListaDeDesejos(String nomeListaDesejos, Cliente cliente) {
        this.nome = nomeListaDesejos;
        this.cliente = cliente;
    }
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<Produto> produtos) {
        this.produtos = produtos;
    }

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}
