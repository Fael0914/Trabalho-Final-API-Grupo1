package org.serratec.Projeto_Final_API.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "cliente")
public class Cliente {
 
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column
	@NotBlank(message = "O nome é obrigatório.")
	private String nome;
	
	@Column
    @Size(min = 11, max = 11, message = "O telefone deve ter 11 digitos")
	@NotBlank(message = "O telefone é obrigatório.")
	private String telefone;

    @NotBlank(message = "Email não pode ser vazio")
	@Column(nullable = false, unique = true)
	private String email;

    @NotBlank(message = "CPF não pode ser vazio")
    @Size(min = 11,  max = 11, message = "CPF deve conter 11 caracteres")
	@Column(nullable = false, unique = true, length = 11)
	private String cpf;

    @OneToMany(mappedBy = "cliente")
    @JsonIgnore
    private List<Pedido> pedidos;
	
	@Embedded
	private Endereco endereco;
	
	private LocalDate dataCadastro = LocalDate.now();
	
	@OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("cliente")
	private List<ListaDeDesejos> listasDeDesejos = new ArrayList<>();
	
	public Cliente () {} // construtor vazio, necessário pelo JPA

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

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}




	public Endereco getEndereco() {
	    return endereco;
	}

	public void setEndereco(Endereco endereco) {
	    this.endereco = endereco;
	}

	public LocalDate getDataCadastro() {
		return dataCadastro;
	}

	public void setDataCadastro(LocalDate dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	public List<ListaDeDesejos> getListaDeDesejos() {
		return listasDeDesejos;
	}

	public void setListaDeDesejos(List<ListaDeDesejos> listaDeDesejos) {
		this.listasDeDesejos = listaDeDesejos;
	}

	
	}
	
	
		
	
	

