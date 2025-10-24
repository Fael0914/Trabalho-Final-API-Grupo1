package org.serratec.Projeto_Final_API.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.CupomPedido;
import org.serratec.Projeto_Final_API.domain.Pedido;
import org.serratec.Projeto_Final_API.domain.StatusPedido;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO para exibir os dados de um Pedido (sem DTOs aninhados para Cliente/Cupom).
 */
public class PedidoResponseDTO {

    private Long id;

    private String clienteNome;
    private String clienteEmail;

    private List<ItemPedidoResponseDTO> itens;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime dataCriacao;

    private StatusPedido status;

    private String cupomNome;
    private Double cupomValor;

    private Double total;

    public PedidoResponseDTO(Pedido pedido) {
        this.id = pedido.getId();

        Cliente cliente = pedido.getCliente();
        if (cliente != null) {
            this.clienteNome = cliente.getNome();
            this.clienteEmail = cliente.getEmail();
        }

        if (pedido.getItens() != null) {
            this.itens = pedido.getItens().stream()
                    .map(ItemPedidoResponseDTO::new)
                    .collect(Collectors.toList());
        }

        this.dataCriacao = pedido.getDataCriacao();
        this.status = pedido.getStatus();

        CupomPedido cupom = pedido.getCupom();
        if (cupom != null) {
            this.cupomNome = cupom.getNome();
            this.cupomValor = cupom.getValor();
        }

        this.total = pedido.getTotal();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }

    public String getClienteEmail() {
        return clienteEmail;
    }

    public void setClienteEmail(String clienteEmail) {
        this.clienteEmail = clienteEmail;
    }

    public List<ItemPedidoResponseDTO> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedidoResponseDTO> itens) {
        this.itens = itens;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public StatusPedido getStatus() {
        return status;
    }

    public void setStatus(StatusPedido status) {
        this.status = status;
    }

    public String getCupomNome() {
        return cupomNome;
    }

    public void setCupomNome(String cupomNome) {
        this.cupomNome = cupomNome;
    }

    public Double getCupomValor() {
        return cupomValor;
    }

    public void setCupomValor(Double cupomValor) {
        this.cupomValor = cupomValor;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }
}