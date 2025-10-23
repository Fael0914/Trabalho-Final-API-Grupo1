package org.serratec.Projeto_Final_API.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.ItemPedido;
import org.serratec.Projeto_Final_API.domain.Pedido;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.exception.NotFoundException;
import org.serratec.Projeto_Final_API.repository.ClienteRepository;
import org.serratec.Projeto_Final_API.repository.PedidoRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    public Pedido criar(Pedido pedido) {
        Cliente cliente = clienteRepository.findById(pedido.getCliente().getId())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));
        pedido.setCliente(cliente);
        pedido.setDataCriacao(LocalDateTime.now());

        if (pedido.getItens() != null) {
            for (ItemPedido item : pedido.getItens()) {
                Produto produto = produtoRepository.findById(item.getProduto().getId())
                        .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + item.getProduto().getId()));
                item.setProduto(produto);
                item.setPedido(pedido);

                // Sempre usar o preço real do produto
                item.setValorVenda(produto.getPreco());
            }
        }

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        // Atualiza total do pedido
        atualizarTotalPedido(pedidoSalvo);

        return pedidoSalvo;
    }

    public Pedido atualizar(Long id, Pedido pedidoAtualizado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        if (pedidoAtualizado.getStatus() != null) {
            pedido.setStatus(pedidoAtualizado.getStatus());
        }

        if (pedidoAtualizado.getItens() != null) {
            pedido.getItens().clear();
            for (ItemPedido item : pedidoAtualizado.getItens()) {
                Produto produto = produtoRepository.findById(item.getProduto().getId())
                        .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + item.getProduto().getId()));
                item.setProduto(produto);
                item.setPedido(pedido);

                // Sempre usar o preço real do produto
                item.setValorVenda(produto.getPreco());

                pedido.getItens().add(item);
            }
        }

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        // Atualiza total do pedido
        atualizarTotalPedido(pedidoSalvo);

        return pedidoSalvo;
    }

    public void deletar(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new NotFoundException("Pedido não encontrado");
        }
        pedidoRepository.deleteById(id);
    }

    // Método auxiliar para atualizar total do pedido
    private void atualizarTotalPedido(Pedido pedido) {
        if (pedido.getItens() != null && !pedido.getItens().isEmpty()) {
            BigDecimal total = pedido.getItens().stream()
                    .map(ItemPedido::getSubtotal)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            pedido.setTotal(total);
            pedidoRepository.save(pedido);
        }
    }
}