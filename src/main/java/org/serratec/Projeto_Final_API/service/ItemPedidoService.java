package org.serratec.Projeto_Final_API.service;

import org.serratec.Projeto_Final_API.domain.ItemPedido;
import org.serratec.Projeto_Final_API.dto.ItemPedidoReponseDTO;
import org.serratec.Projeto_Final_API.exception.ItemPedidoException;
import org.serratec.Projeto_Final_API.repository.ItemPedidoRepository;
import org.serratec.Projeto_Final_API.repository.PedidoRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class ItemPedidoService {

	
	@Autowired
	private ItemPedidoRepository itemPedidoRepository;
	
	@Autowired
	private PedidoRepository pedidoRepository;
	
	@Autowired
	private ProdutoRepository produtoRepository;

	public ItemPedido getById(Long id) {
		 return itemPedidoRepository.findById(id)
					.orElseThrow(() -> new ItemPedidoException("Item com o id " + id + " não encontrado com ID: "));
			}
		
	

	public Object getItensByPedido(Long pedidoId) {
		// TODO Auto-generated method stub
		return null;
	}

	public Object adicionarItem(ItemPedidoReponseDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}

	public Object atualizarItem(Long id, ItemPedidoReponseDTO dto) {
		// TODO Auto-generated method stub
		return null;
	}

	public void removerItem(Long id) {
		// TODO Auto-generated method stub
		
	}
	
	
}
