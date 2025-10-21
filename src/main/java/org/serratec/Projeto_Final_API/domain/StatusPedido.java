package org.serratec.Projeto_Final_API.domain;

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

	private String StatusPedido;

	private StatusPedido(String statusPedido) {
		StatusPedido = statusPedido;
	}

	public String getStatusPedido() {
		return StatusPedido;
	}

	public void setStatusPedido(String statusPedido) {
		StatusPedido = statusPedido;
	}
	
	
}
