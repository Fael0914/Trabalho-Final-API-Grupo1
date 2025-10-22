//package org.serratec.Projeto_Final_API.controller;
//
//import java.util.List;
//
//import org.serratec.Projeto_Final_API.dto.ItemPedidoReponseDTO;
//import org.serratec.Projeto_Final_API.service.ItemPedidoService;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/itemPedido")
//public class ItemPedidoController {
//
//	private ItemPedidoService itemPedidoService;
//
//	@GetMapping("/{id}")
//	public ResponseEntity<ItemPedidoReponseDTO> getById(@PathVariable Long id) {
//		return ResponseEntity.ok(ItemPedidoService.getById(id));
//	}
//
//	@GetMapping("/pedido/{pedidoId}")
//	public ResponseEntity<List<ItemPedidoReponseDTO>> getItensByPedido(@PathVariable Long pedidoId) {
//		return ResponseEntity.ok(itemPedidoService.getItensByPedido(pedidoId));
//	}
//
//	@PostMapping
//	public ResponseEntity<ItemPedidoReponseDTO> adicionarItem(@RequestBody ItemPedidoReponseDTO dto) {
//		return ResponseEntity.status(HttpStatus.CREATED).body(itemPedidoService.adicionarItem(dto));
//	}
//
//	@PutMapping("/{id}")
//	public ResponseEntity<ItemPedidoReponseDTO> atualizarItem(@PathVariable Long id,
//			@RequestBody ItemPedidoReponseDTO dto) {
//		return ResponseEntity.ok(itemPedidoService.atualizarItem(id, dto));
//	}
//
//	@DeleteMapping("/{id}")
//	public ResponseEntity<Void> removerItem(@PathVariable Long id) {
//		itemPedidoService.removerItem(id);
//		return ResponseEntity.noContent().build();
//	}
//}
