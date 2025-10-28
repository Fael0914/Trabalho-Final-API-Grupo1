package org.serratec.Projeto_Final_API.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.serratec.Projeto_Final_API.domain.Avaliacao;
import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.Produto;

import java.time.LocalDateTime;

public class AvaliacaoResponseDTO {

    private Long id;
    private Integer nota;
    private String titulo;
    private String comentario;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime dataCriacao;

    private String clienteNome;
    private String produtoNome;

    public AvaliacaoResponseDTO(Avaliacao avaliacao) {
        this.id = avaliacao.getId();
        this.nota = avaliacao.getNota();
        this.titulo = avaliacao.getTitulo();
        this.comentario = avaliacao.getComentario();
        this.dataCriacao = avaliacao.getDataCriacao();

        Cliente cliente = avaliacao.getCliente();
        if (cliente != null) {
            this.clienteNome = cliente.getNome();
        }

        Produto produto = avaliacao.getProduto();
        if (produto != null) {
            this.produtoNome = produto.getNome();
        }
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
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
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }
    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    public String getClienteNome() {
        return clienteNome;
    }
    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }
    public String getProdutoNome() {
        return produtoNome;
    }
    public void setProdutoNome(String produtoNome) {
        this.produtoNome = produtoNome;
    }
}