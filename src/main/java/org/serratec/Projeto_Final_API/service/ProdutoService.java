package org.serratec.Projeto_Final_API.service;

import jakarta.transaction.Transactional;
import org.serratec.Projeto_Final_API.domain.Categoria;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.dto.CategoriaResponseDTO;
import org.serratec.Projeto_Final_API.dto.ProdutoRequestDTO;
import org.serratec.Projeto_Final_API.dto.ProdutoResponseDTO;
import org.serratec.Projeto_Final_API.exception.ItemPedidoException;
import org.serratec.Projeto_Final_API.exception.NotFoundException;
import org.serratec.Projeto_Final_API.repository.CategoriaRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;
    
    @Autowired
    private FotoService fotoService;

    
    public ProdutoResponseDTO adicionarImagemUri(Produto produto) {
		URI uri = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}/foto")
				.buildAndExpand(produto.getId())
				.toUri();
		
		ProdutoResponseDTO dto = new ProdutoResponseDTO();
	    dto.setNome(produto.getNome());
	    dto.setDescricao(produto.getDescricao());
	    dto.setPreco(produto.getPreco());
        dto.setQuantidade(produto.getQuantidade());

	    if (produto.getCategoria() != null) {
	        dto.setCategoria(new CategoriaResponseDTO(
	                produto.getCategoria().getId(),
	                produto.getCategoria().getNome()
	        ));
	    }

	    dto.setUrl(uri.toString());
	    return dto;
	}
    public List<ProdutoResponseDTO> listarTodos() {
        List<Produto> produtos = produtoRepository.findAll();

        List<ProdutoResponseDTO> produtoResponseDTOs = new ArrayList<>();

        for (Produto produto : produtos) {
            ProdutoResponseDTO produtoResponseDTO = new ProdutoResponseDTO(produto);
            produtoResponseDTOs.add(produtoResponseDTO);
        }

        return produtoResponseDTOs;
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        Optional<Produto> produtoOpt = produtoRepository.findById(id);

        if (produtoOpt.isEmpty()) {
            throw new NotFoundException("Produto não encontrado com ID: " + id);
        }
        ProdutoResponseDTO produtoResponseDTO = new ProdutoResponseDTO(produtoOpt.get());
        return produtoResponseDTO;
    }

    public ProdutoResponseDTO salvar(ProdutoRequestDTO produtoRequestDTO, MultipartFile file) throws IOException {
        Optional<Categoria> categoriaOpt = categoriaRepository.findById(produtoRequestDTO.getIdCategoria());

        if (categoriaOpt.isEmpty()) {
            throw new NotFoundException("Categoria não encontrada com ID: " + produtoRequestDTO.getIdCategoria());
        }
        Produto produto = new Produto();
        fotoService.inserir(produto, file);
        produto.setNome(produtoRequestDTO.getNome());
        produto.setPreco(produtoRequestDTO.getPreco());
        if (produtoRequestDTO.getDescricao() != null) {
            produto.setDescricao(produtoRequestDTO.getDescricao());
        }
        produto.setCategoria(categoriaOpt.get());
        produto.setQuantidadeEstoque(produtoRequestDTO.getQuantidadeEstoque() == null ? 0 : produtoRequestDTO.getQuantidadeEstoque());
        produto.setQuantidade(produtoRequestDTO.getQuantidade());
        produto = produtoRepository.save(produto);
        ProdutoResponseDTO produtoResponseDTO = new ProdutoResponseDTO(produto);
        return produtoResponseDTO;
    }

    public ProdutoResponseDTO editar(Long id, ProdutoRequestDTO produtoRequestDTO) {
        Optional<Produto> produtoOpt = produtoRepository.findById(id);
        if (produtoOpt.isEmpty()) {
            throw new NotFoundException("Produto não encontrado com ID: " + id);
        }
        Produto produto = produtoOpt.get();
        Optional<Categoria> categoriaOpt = categoriaRepository.findById(produtoRequestDTO.getIdCategoria());
        if (categoriaOpt.isEmpty()) {
            throw new NotFoundException("Categoria não encontrada com ID: " + produtoRequestDTO.getIdCategoria());
        }
        produto.setNome(produtoRequestDTO.getNome());
        produto.setPreco(produtoRequestDTO.getPreco());
        if (produtoRequestDTO.getDescricao() != null) {
            produto.setDescricao(produtoRequestDTO.getDescricao());
        }
        produto.setCategoria(categoriaOpt.get());
        if (produtoRequestDTO.getQuantidadeEstoque() != null) {
            produto.setQuantidadeEstoque(produtoRequestDTO.getQuantidadeEstoque());
        }

        produto = produtoRepository.save(produto);
        ProdutoResponseDTO produtoResponseDTO = new ProdutoResponseDTO(produto);
        return produtoResponseDTO;
    }

//  Debita uma quantidade do estoque de um produto.
//  Usado internamente pelo PedidoService.
    @Transactional
    public void debitarEstoque(Long produtoId, Integer quantidade) {
        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado [debitarEstoque]: " + produtoId));

        Long quantidadeLong = Long.valueOf(quantidade);

        if (produto.getQuantidade() == null || produto.getQuantidade() < quantidadeLong) {
            throw new ItemPedidoException("Estoque indisponível para: " + produto.getNome());
        }

        produto.setQuantidade(produto.getQuantidade() - quantidadeLong);
        produtoRepository.save(produto);
    }


//  Credita uma quantidade ao estoque de um produto.
//  Usado internamente pelo PedidoService (ex: atualização de pedido).
    @Transactional
    public void creditarEstoque(Long produtoId, Integer quantidade) {
        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado [creditarEstoque]: " + produtoId));

        Long quantidadeLong = Long.valueOf(quantidade);
        Long estoqueAtual = (produto.getQuantidade() == null) ? 0L : produto.getQuantidade();

        produto.setQuantidade(estoqueAtual + quantidadeLong);
        produtoRepository.save(produto);
    }

	public   ProdutoResponseDTO inserir(Produto produto, MultipartFile file) throws IOException {
		produto = produtoRepository.save(produto);
		fotoService.inserir(produto, file);
		return adicionarImagemUri(produto);
	}

    @Transactional
    public Integer consultarEstoque(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + id));
        return produto.getQuantidadeEstoque();
    }

    @Transactional
    public Integer entradaEstoque(Long id, Integer quantidade) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + id));

        produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() + quantidade);
        produtoRepository.save(produto);
        return produto.getQuantidadeEstoque();
    }

    @Transactional
    public Integer saidaEstoque(Long id, Integer quantidade) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Produto não encontrado: " + id));

        if (produto.getQuantidadeEstoque() < quantidade) {
            throw new IllegalArgumentException("Estoque insuficiente. Estoque atual: " + produto.getQuantidadeEstoque());
        }

        produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
        produtoRepository.save(produto);
        return produto.getQuantidadeEstoque();
    }
}

