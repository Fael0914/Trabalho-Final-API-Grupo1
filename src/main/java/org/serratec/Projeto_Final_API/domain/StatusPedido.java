package org.serratec.Projeto_Final_API.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.serratec.Projeto_Final_API.exception.EnumValidationException;

public enum StatusPedido {

    RECEBIDO("Pedido recebido"),
    PAGAMENTO("Pagamento aprovado"),
    SEPARACAO("Pedido em separação"),
    ENVIADO("Pedido enviado"),
    TRANSITO("Pedido em trânsito"),
    ENTREGA("Saiu para entrega"),
    ENTREGUE("Pedido entregue"),
    FINALIZADO("Pedido finalizado"),
    CANCELADO("Pedido cancelado");

    private final String descricao;

    private StatusPedido(String descricao) {
        this.descricao = descricao;
    }

    @JsonValue
    public String getDescricao() {
        return descricao;
    }

    @JsonCreator
    public static StatusPedido fromString(String value) throws EnumValidationException {
        if (value == null || value.isBlank()) {
            throw new EnumValidationException("Status do pedido não pode ser vazio");
        }

        for (StatusPedido status : StatusPedido.values()) {
            if (status.name().equalsIgnoreCase(value) || status.getDescricao().equalsIgnoreCase(value)) {
                return status;
            }
        }

        throw new EnumValidationException("Status do pedido inválido: " + value);
    }
}