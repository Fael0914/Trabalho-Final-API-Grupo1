package org.serratec.Projeto_Final_API.dto;

public class CategoriaResponseDTO {
	
    private String nome;

    public CategoriaResponseDTO(Long id, String nome) {
        this.nome = nome;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
