package org.serratec.Projeto_Final_API.dto;

import jakarta.validation.constraints.*;

public class AvaliacaoRequestDTO {

    @NotNull(message = "O ID do cliente é obrigatório.")
    private Long idCliente;

    @NotNull(message = "O ID do produto é obrigatório.")
    private Long idProduto;

    @NotNull(message = "A nota é obrigatória.")
    @Min(value = 1, message = "A nota deve ser no mínimo 1")
    @Max(value = 5, message = "A nota deve ser no máximo 5")
    private Integer nota;

    @NotBlank(message = "O título é obrigatório.")
    private String titulo;

    private String comentario;

    public Long getIdCliente() {
        return idCliente;
    }
    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }
    public Long getIdProduto() {
        return idProduto;
    }
    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }
    public Integer getNota() {
        return nota;
    }
    public void setNota(Integer nota) {
        this.nota = nota;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getComentario() {
        return comentario;
    }
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
}