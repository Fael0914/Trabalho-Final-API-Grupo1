package org.serratec.Projeto_Final_API.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cliente cliente;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ItemPedido> itens;

    private LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    @ManyToOne
    @JoinColumn(name = "cupom_id")
    private CupomPedido cupom;

    @Column(name = "total")
    private double total;

    public double aplicarCupom(Double total) {
        if (cupom == null || cupom.getValor() == null || cupom.getValor() <= 0) {
            return total;
        }
        double desconto = cupom.getValor();

           if (desconto != 10 && total < 100) {
               throw new IllegalArgumentException("O cupom não pode ser aplicado nesse valor");
           }
           if(desconto != 20 && total < 200) {
               throw new IllegalArgumentException("O cupom não pode ser aplicado nesse valor");
           }
            if(desconto != 50 && total < 500) {
                throw new IllegalArgumentException("O cupom não pode ser aplicado nesse valor");
        }
            double novoTotal = total - (total * desconto / 100);
            if(novoTotal < 0) {
                novoTotal = 0;
            }
            return novoTotal;
       }




    public Pedido() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<ItemPedido> getItens() { return itens; }
    public void setItens(List<ItemPedido> itens) { this.itens = itens; }

    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(LocalDateTime dataCriacao) { this.dataCriacao = dataCriacao; }

    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { this.status = status; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public CupomPedido getCupom() {
        return cupom;
    }

    public void setCupom(CupomPedido cupom) {
        this.cupom = cupom;
    }
}