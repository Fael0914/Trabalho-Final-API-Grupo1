package org.serratec.Projeto_Final_API.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.transaction.Transactional;
import org.serratec.Projeto_Final_API.domain.*;
import org.serratec.Projeto_Final_API.dto.ItemPedidoRequestDTO;
import org.serratec.Projeto_Final_API.dto.PedidoRequestDTO;
import org.serratec.Projeto_Final_API.dto.PedidoResponseDTO;
import org.serratec.Projeto_Final_API.exception.EnumValidationException;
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

    public List<PedidoResponseDTO> listarTodos() {
        return pedidoRepository.findAll().stream()
                .map(PedidoResponseDTO::new)
                .collect(Collectors.toList());
    }

    public PedidoResponseDTO buscarPorId(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));
        return new PedidoResponseDTO(pedido);
    }

    @Transactional
    public PedidoResponseDTO criar(PedidoRequestDTO dto) throws EnumValidationException {
        Pedido pedido = new Pedido();

        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));
        pedido.setCliente(cliente);
        pedido.setDataCriacao(LocalDateTime.now());

        if (dto.getStatus() != null) {
            pedido.setStatus(StatusPedido.fromString(dto.getStatus()));
        } else {
            pedido.setStatus(StatusPedido.RECEBIDO);
        }

        if (dto.getItens() == null || dto.getItens().isEmpty()) {
            throw new ItemPedidoException("O pedido não pode estar vazio.");
        }

        List<ItemPedido> itensEntidade = new ArrayList<>();
        for (ItemPedidoRequestDTO itemDto : dto.getItens()) {
            Produto produto = produtoRepository.findById(itemDto.getIdProduto())
                    .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + itemDto.getIdProduto()));

            if (itemDto.getQuantidade() == null || itemDto.getQuantidade() <= 0) {
                throw new ItemPedidoException("Quantidade inválida para o item: " + produto.getNome());
            }

            if (produto.getQuantidadeEstoque() == null || itemDto.getQuantidade() > produto.getQuantidadeEstoque()) {
                throw new ItemPedidoException("Estoque indisponível para: " + produto.getNome()
                        + " | Disponível: " + produto.getQuantidadeEstoque());
            }

            ItemPedido item = new ItemPedido();
            item.setProduto(produto);
            item.setPedido(pedido);
            item.setValorVenda(produto.getPreco());
            item.setDesconto(itemDto.getDesconto() != null ? itemDto.getDesconto() : 0.0);
            item.setQuantidade(itemDto.getQuantidade());
            itensEntidade.add(item);
        }
        pedido.setItens(itensEntidade);

        if (dto.getIdCupom() != null) {
            pedido.setCupom(cupomRepository.findById(dto.getIdCupom())
                    .orElseThrow(() -> new NotFoundException("Cupom não encontrado")));
        }

        atualizarTotalPedido(pedido);
        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        for (ItemPedido item : pedidoSalvo.getItens()) {
            produtoService.debitarEstoque(item.getProduto().getId(), item.getQuantidade());
        }

        return new PedidoResponseDTO(pedidoSalvo);
    }

    @Transactional
    public PedidoResponseDTO atualizar(Long id, PedidoRequestDTO dto) throws EnumValidationException {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        if (dto.getStatus() != null) {
            pedido.setStatus(StatusPedido.fromString(dto.getStatus()));
        }

        List<ItemPedido> itensAnteriores = new ArrayList<>(pedido.getItens());
        for (ItemPedido itemAntigo : itensAnteriores) {
            produtoService.creditarEstoque(itemAntigo.getProduto().getId(), itemAntigo.getQuantidade());
        }

        pedido.getItens().clear();

        List<ItemPedido> itensNovos = new ArrayList<>();
        if (dto.getItens() == null || dto.getItens().isEmpty()) {
            throw new ItemPedidoException("O pedido não pode ficar vazio.");
        }

        for (ItemPedidoRequestDTO itemDto : dto.getItens()) {
            Produto produto = produtoRepository.findById(itemDto.getIdProduto())
                    .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + itemDto.getIdProduto()));

            if (itemDto.getQuantidade() == null || itemDto.getQuantidade() <= 0) {
                throw new ItemPedidoException("Quantidade inválida para o item: " + produto.getNome());
            }

            if (produto.getQuantidadeEstoque() == null || itemDto.getQuantidade() > produto.getQuantidadeEstoque()) {
                throw new ItemPedidoException("Estoque indisponível para: " + produto.getNome()
                        + " | Disponível: " + produto.getQuantidadeEstoque());
            }

            ItemPedido item = new ItemPedido();
            item.setProduto(produto);
            item.setPedido(pedido);
            item.setValorVenda(produto.getPreco());
            item.setQuantidade(itemDto.getQuantidade());
            itensNovos.add(item);
        }
        pedido.getItens().addAll(itensNovos);

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        for (ItemPedido item : pedidoSalvo.getItens()) {
            produtoService.debitarEstoque(item.getProduto().getId(), item.getQuantidade());
        }

        atualizarTotalPedido(pedidoSalvo);

        return new PedidoResponseDTO(pedidoSalvo);
    }

    @Transactional
    public void deletar(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado"));

        pedidoRepository.delete(pedido);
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