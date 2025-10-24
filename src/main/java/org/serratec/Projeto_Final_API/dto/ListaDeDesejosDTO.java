
package org.serratec.Projeto_Final_API.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ListaDeDesejosDTO {

    @NotBlank(message = "O nome da lista de desejos é obrigatório.")
    private String nome;

    // Apenas o ID é necessário para fazer a associação no Service
    @NotNull(message = "O ID do Cliente é obrigatório.")
    private Long clienteId;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Long getClienteId() {
		return clienteId;
	}

	public void setClienteId(Long clienteId) {
		this.clienteId = clienteId;
	}
    
   
}