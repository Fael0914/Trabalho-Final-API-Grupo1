package org.serratec.Projeto_Final_API.dto;

import java.util.List;
import java.util.stream.Collectors;

import org.serratec.Projeto_Final_API.domain.ListaDeDesejos;

public class ListaDeDesejosResponseDTO {

    // Dados da Lista de Desejos
    private Long idListaDesejos;
    private String nomeListaDesejos;

    // Dados do Cliente
    private Long idCliente;
    private String nomeCliente;

    // Lista de Produtos (somente id, nome, preco e foto)
    private List<ProdutoResumoDTO> produtos;

    public ListaDeDesejosResponseDTO() {}

    public ListaDeDesejosResponseDTO(ListaDeDesejos lista) {
        this.idListaDesejos = lista.getId();
        this.nomeListaDesejos = lista.getNome();
        this.idCliente = lista.getCliente() != null ? lista.getCliente().getId() : null;
        this.nomeCliente = lista.getCliente() != null ? lista.getCliente().getNome() : null;

        this.produtos = lista.getProdutos().stream()
                .map(ProdutoResumoDTO::new)
                .collect(Collectors.toList());
    }

    // Getters e Setters
    public Long getIdListaDesejos() {
        return idListaDesejos;
    }

    public void setIdListaDesejos(Long idListaDesejos) {
        this.idListaDesejos = idListaDesejos;
    }

    public String getNomeListaDesejos() {
        return nomeListaDesejos;
    }

    public void setNomeListaDesejos(String nomeListaDesejos) {
        this.nomeListaDesejos = nomeListaDesejos;
    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public List<ProdutoResumoDTO> getProdutos() {
        return produtos;
    }

    public void setProdutos(List<ProdutoResumoDTO> produtos) {
        this.produtos = produtos;
    }
}
