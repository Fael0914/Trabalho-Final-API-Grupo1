package org.serratec.Projeto_Final_API.service;

import org.serratec.Projeto_Final_API.domain.Categoria;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.dto.ProdutoRequestDTO;
import org.serratec.Projeto_Final_API.dto.ProdutoResponseDTO;
import org.serratec.Projeto_Final_API.exception.NotFoundException;
import org.serratec.Projeto_Final_API.repository.CategoriaRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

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

    public ProdutoResponseDTO salvar(ProdutoRequestDTO produtoRequestDTO) {
        Optional<Categoria> categoriaOpt = categoriaRepository.findById(produtoRequestDTO.getIdCategoria());

        if (categoriaOpt.isEmpty()) {
            throw new NotFoundException("Categoria não encontrada com ID: " + produtoRequestDTO.getIdCategoria());
        }
        Produto produto = new Produto();
        produto.setNome(produtoRequestDTO.getNome());
        produto.setPreco(produtoRequestDTO.getPreco());
        if (produtoRequestDTO.getDescricao() != null) {
            produto.setDescricao(produtoRequestDTO.getDescricao());
        }
        produto.setCategoria(categoriaOpt.get());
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

        produto = produtoRepository.save(produto);
        ProdutoResponseDTO produtoResponseDTO = new ProdutoResponseDTO(produto);
        return produtoResponseDTO;
    }
}
