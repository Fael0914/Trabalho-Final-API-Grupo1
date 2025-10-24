 package org.serratec.Projeto_Final_API.service;

import jakarta.transaction.Transactional;
import org.serratec.Projeto_Final_API.domain.Categoria;
import org.serratec.Projeto_Final_API.dto.CategoriaResponseDTO;
import org.serratec.Projeto_Final_API.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<CategoriaResponseDTO> listarTodas() {
        return categoriaRepository.findAll()
                .stream()
                .map(c -> new CategoriaResponseDTO(c.getId(), c.getNome()))
                .collect(Collectors.toList());
    }

    public CategoriaResponseDTO buscarPorId(Long id) {
        Optional<Categoria> categoriaOpt = categoriaRepository.findById(id);
        return categoriaOpt.map(c -> new CategoriaResponseDTO(c.getId(), c.getNome())).orElse(null);
    }

    public CategoriaResponseDTO salvar(Categoria categoria) {
        Categoria nova = categoriaRepository.save(categoria);
        return new CategoriaResponseDTO(nova.getId(), nova.getNome());
    }

    public CategoriaResponseDTO atualizar(Long id, Categoria categoriaAtualizada) {
        Categoria categoriaExistente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não encontrada!"));

        categoriaExistente.setNome(categoriaAtualizada.getNome());
        categoriaExistente.setDescricao(categoriaAtualizada.getDescricao());

        Categoria salva = categoriaRepository.save(categoriaExistente);
        return new CategoriaResponseDTO(salva.getId(), salva.getNome());
    }

    @Transactional
    public void deletar(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new RuntimeException("Categoria não encontrada para exclusão.");
        }
        categoriaRepository.deleteById(id);
    }
}
