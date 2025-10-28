package org.serratec.Projeto_Final_API.service;

import java.util.List;
import java.util.stream.Collectors;

import org.serratec.Projeto_Final_API.domain.Categoria;
import org.serratec.Projeto_Final_API.dto.CategoriaResponseDTO;
import org.serratec.Projeto_Final_API.exception.ControllerExceptionHandler;
import org.serratec.Projeto_Final_API.repository.CategoriaRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;
    
    @Autowired
    private ProdutoRepository produtoRepository;

    public List<CategoriaResponseDTO> listarTodas() {
        return categoriaRepository.findAll()
                .stream()
                .map(c -> new CategoriaResponseDTO(c.getId(), c.getNome()))
                .collect(Collectors.toList());
    }

    public CategoriaResponseDTO buscarPorId(Long id) {
        Categoria c = categoriaRepository.findById(id)
                .orElseThrow(() -> new ControllerExceptionHandler.EntityNotFoundException(
                        "Categoria com ID " + id + " não encontrada."));
        return new CategoriaResponseDTO(c.getId(), c.getNome());
    }

    public CategoriaResponseDTO salvar(Categoria categoria) {
        Categoria nova = categoriaRepository.save(categoria);
        return new CategoriaResponseDTO(nova.getId(), nova.getNome());
    }

    public CategoriaResponseDTO atualizar(Long id, Categoria categoriaAtualizada) {
        Categoria categoriaExistente = categoriaRepository.findById(id)
                .orElseThrow(() -> new ControllerExceptionHandler.EntityNotFoundException(
                        "Categoria com ID " + id + " não encontrada."));

        categoriaExistente.setNome(categoriaAtualizada.getNome());
        categoriaExistente.setDescricao(categoriaAtualizada.getDescricao());

        Categoria salva = categoriaRepository.save(categoriaExistente);
        return new CategoriaResponseDTO(salva.getId(), salva.getNome());
    }

    @Transactional
    public void deletar(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ControllerExceptionHandler.EntityNotFoundException(
                    "Categoria com ID " + id + " não encontrada para exclusão.");
            
        }
        if(produtoRepository.existsByCategoriaId(id)) {
        	throw new ControllerExceptionHandler.EntityNotFoundException(
        			"Categoria com o id " + id + " não pode ser excluida, pois está vinculada a produtos");
        }
        categoriaRepository.deleteById(id);
    }
}
