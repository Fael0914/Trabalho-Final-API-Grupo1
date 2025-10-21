package org.serratec.Projeto_Final_API.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Pedido {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

    private Double valorVenda;

    private Double valorDesconto;

    private Integer quantidade;

    private LocalDateTime dataPedido = LocalDateTime.now();

	@Column
	private StatusPedido statusPedido;
	 
	@ManyToOne
	private Cliente cliente;

    //Um pedido pode conter vários produtos.
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<ItemPedido> itens;



//   * **`Pedido.java`**
//            * Relacionamento `@ManyToOne` com `Cliente`.
//            * Campo `StatusPedido` (Enum).
//            * Relacionamento `@OneToMany` com `ItemPedido`.
//            * **`ItemPedido.java`** (Entidade de Junção N-N)
//            * Chave Composta (ID Pedido + ID Produto) ou ID próprio.
//            * `@ManyToOne` com `Pedido`.
//            * `@ManyToOne` com `Produto`.
//            * Atributos: `valor_venda`, `desconto`, `quantidade`.
	
		
	
}
