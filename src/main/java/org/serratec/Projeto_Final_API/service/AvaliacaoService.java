package org.serratec.Projeto_Final_API.service;

import jakarta.transaction.Transactional;
import org.serratec.Projeto_Final_API.domain.Avaliacao;
import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.dto.AvaliacaoRequestDTO;
import org.serratec.Projeto_Final_API.dto.AvaliacaoResponseDTO;
import org.serratec.Projeto_Final_API.exception.BadRequestException;
import org.serratec.Projeto_Final_API.exception.NotFoundException;
import org.serratec.Projeto_Final_API.repository.AvaliacaoRepository;
import org.serratec.Projeto_Final_API.repository.ClienteRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AvaliacaoService {

    @Autowired
    private AvaliacaoRepository avaliacaoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;


    public List<AvaliacaoResponseDTO> listarTodos() {
        return avaliacaoRepository.findAll().stream()
                .map(AvaliacaoResponseDTO::new)
                .collect(Collectors.toList());
    }


    public AvaliacaoResponseDTO buscarPorId(Long id) {
        Avaliacao avaliacao = avaliacaoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Avaliação não encontrada com ID: " + id));
        return new AvaliacaoResponseDTO(avaliacao);
    }


    @Transactional
    public AvaliacaoResponseDTO criar(AvaliacaoRequestDTO dto) {
        Optional<Avaliacao> avaliacaoExistente = avaliacaoRepository.findByClienteIdAndProdutoId(dto.getIdCliente(), dto.getIdProduto());
        if (avaliacaoExistente.isPresent()) {
            throw new BadRequestException("Operação não permitida. Este cliente já avaliou este produto.");
        }

        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado com ID: " + dto.getIdCliente()));

        Produto produto = produtoRepository.findById(dto.getIdProduto())
                .orElseThrow(() -> new NotFoundException("Produto não encontrado com ID: " + dto.getIdProduto()));

        Avaliacao avaliacao = new Avaliacao();
        avaliacao.setCliente(cliente);
        avaliacao.setProduto(produto);
        avaliacao.setNota(dto.getNota());
        avaliacao.setTitulo(dto.getTitulo());
        avaliacao.setComentario(dto.getComentario());
        avaliacao.setDataCriacao(LocalDateTime.now());

        Avaliacao avaliacaoSalva = avaliacaoRepository.save(avaliacao);
        return new AvaliacaoResponseDTO(avaliacaoSalva);
    }


    @Transactional
    public AvaliacaoResponseDTO editar(Long id, AvaliacaoRequestDTO dto) {
        Avaliacao avaliacao = avaliacaoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Avaliação não encontrada com ID: " + id));

        if (!avaliacao.getCliente().getId().equals(dto.getIdCliente())) {
            throw new BadRequestException("Operação não permitida. O Cliente só pode editar suas próprias avaliações.");
        }

        if (!avaliacao.getProduto().getId().equals(dto.getIdProduto())) {
            throw new BadRequestException("Não é permitido alterar o produto de uma avaliação existente.");
        }

        avaliacao.setNota(dto.getNota());
        avaliacao.setTitulo(dto.getTitulo());
        avaliacao.setComentario(dto.getComentario());

        Avaliacao avaliacaoAtualizada = avaliacaoRepository.save(avaliacao);
        return new AvaliacaoResponseDTO(avaliacaoAtualizada);
    }


    @Transactional
    public void deletar(Long id, Long idCliente) {
        Avaliacao avaliacao = avaliacaoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Avaliação não encontrada com ID: " + id));

        if (!avaliacao.getCliente().getId().equals(idCliente)) {
            throw new BadRequestException("Operação não permitida. O Cliente só pode deletar suas próprias avaliações.");
        }

        avaliacaoRepository.delete(avaliacao);
    }
}