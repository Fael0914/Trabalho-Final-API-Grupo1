package org.serratec.Projeto_Final_API.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;
import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.ItemPedido;
import org.serratec.Projeto_Final_API.domain.Pedido;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.exception.ItemPedidoException;
import org.serratec.Projeto_Final_API.exception.NotFoundException;
import org.serratec.Projeto_Final_API.repository.ClienteRepository;
import org.serratec.Projeto_Final_API.repository.CupomRepository;
import org.serratec.Projeto_Final_API.repository.PedidoRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    CupomRepository cupomRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ProdutoService produtoService;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    @Transactional
    public Pedido criar(Pedido pedido) {
        Cliente cliente = clienteRepository.findById(pedido.getCliente().getId())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));
        pedido.setCliente(cliente);
        pedido.setDataCriacao(LocalDateTime.now());

        if (pedido.getItens() == null || pedido.getItens().isEmpty()) {
            throw new ItemPedidoException("O pedido não pode estar vazio.");
        }

        for (ItemPedido item : pedido.getItens()) {
            Produto produto = produtoRepository.findById(item.getProduto().getId())
                    .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + item.getProduto().getId()));

            if (item.getQuantidade() == null || item.getQuantidade() <= 0) {
                throw new ItemPedidoException("Quantidade inválida para o item: " + produto.getNome());
            }

            if (produto.getQuantidadeEstoque() == null || item.getQuantidade() > produto.getQuantidadeEstoque()) {
                throw new ItemPedidoException("Estoque indisponível para: " + produto.getNome()
                        + " | Disponível: " + produto.getQuantidadeEstoque());
            }

            item.setProduto(produto);
            item.setPedido(pedido);
            item.setValorVenda(produto.getPreco());
        }

        if (pedido.getCupom() != null && pedido.getCupom().getId() != null) {
            pedido.setCupom(cupomRepository.findById(pedido.getCupom().getId())
                    .orElseThrow(() -> new NotFoundException("Cupom não encontrado")));
        }

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        for (ItemPedido item : pedidoSalvo.getItens()) {
            produtoService.debitarEstoque(item.getProduto().getId(), item.getQuantidade());
        }

        atualizarTotalPedido(pedido);
        return pedidoSalvo;
    }

    @Transactional
    public Pedido atualizar(Long id, Pedido pedidoAtualizado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        if (pedidoAtualizado.getStatus() != null) {
            pedido.setStatus(pedidoAtualizado.getStatus());
        }

        // Restaura o estoque dos itens anteriores
        List<ItemPedido> itensAnteriores = new ArrayList<>(pedido.getItens());
        for (ItemPedido itemAntigo : itensAnteriores) {
            produtoService.creditarEstoque(itemAntigo.getProduto().getId(), itemAntigo.getQuantidade());
        }

        pedido.getItens().clear();

        List<ItemPedido> itensNovos = (pedidoAtualizado.getItens() != null) ? pedidoAtualizado.getItens() : new ArrayList<>();
        if (itensNovos.isEmpty()) {
            throw new ItemPedidoException("O pedido não pode ficar vazio.");
        }

        // Valida e processa os novos itens
        for (ItemPedido item : itensNovos) {
            Produto produto = produtoRepository.findById(item.getProduto().getId())
                    .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + item.getProduto().getId()));

            if (item.getQuantidade() == null || item.getQuantidade() <= 0) {
                throw new ItemPedidoException("Quantidade inválida para o item: " + produto.getNome());
            }

            if (produto.getQuantidadeEstoque() == null || item.getQuantidade() > produto.getQuantidadeEstoque()) {
                throw new ItemPedidoException("Estoque indisponível para: " + produto.getNome()
                        + " | Disponível: " + produto.getQuantidadeEstoque());
            }

            item.setProduto(produto);
            item.setPedido(pedido);
            item.setValorVenda(produto.getPreco());
            pedido.getItens().add(item);
        }

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        for (ItemPedido item : pedidoSalvo.getItens()) {
            produtoService.debitarEstoque(item.getProduto().getId(), item.getQuantidade());
        }

        atualizarTotalPedido(pedidoSalvo);
        return pedidoSalvo;
    }

    public void deletar(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new NotFoundException("Pedido não encontrado");
        }
        pedidoRepository.deleteById(id);
    }

    private void atualizarTotalPedido(Pedido pedido) {
        if (pedido.getItens() != null && !pedido.getItens().isEmpty()) {
            double total = pedido.getItens().stream()
                    .mapToDouble(ItemPedido::getSubtotal)
                    .sum();
            total = pedido.aplicarCupom(total);
            pedido.setTotal(total);
        } else {
            pedido.setTotal(0.0);
        }
    }
}