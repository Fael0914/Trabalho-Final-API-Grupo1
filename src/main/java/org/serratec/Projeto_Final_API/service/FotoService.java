package org.serratec.Projeto_Final_API.service;

import java.io.IOException;
import java.util.Optional;

import org.serratec.Projeto_Final_API.domain.Foto;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.exception.NotFoundException;
import org.serratec.Projeto_Final_API.repository.FotoRepository;
import org.serratec.Projeto_Final_API.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FotoService {

	@Autowired
	private FotoRepository fotoRepository;
	
	@Autowired
	private ProdutoRepository produtoRepository;
	
	public Foto inserir(Produto produto, MultipartFile file) throws IOException {
		Foto foto = new Foto();
		try {
		foto.setNome(file.getName());
		foto.setTipo(file.getContentType());
		foto.setDados(file.getBytes());
		foto.setProduto(produto);
		return fotoRepository.save(foto);
		} catch (IOException excecao) {
	        throw new IOException("Erro ao ler o arquivo. " + excecao.getMessage(), excecao);//erros de I/O (Input/Output) —  problemas ao ler o arquivo da foto.
	    }
	}
	
	@Transactional
	public Foto buscarPorIdProduto(Long idProduto) {
	    if (idProduto == null) {
	        throw new IllegalArgumentException("Id inválido");
	    }
	    Produto produto = produtoRepository.findById(idProduto)
	            .orElseThrow(() -> new NotFoundException("Produto não encontrado com ID: " + idProduto));

	    Optional<Foto> fotoOpt = fotoRepository.findByProduto(produto);
	    if (fotoOpt.isEmpty()) {
	        throw new NotFoundException("Foto não encontrada para o produto com ID: " + idProduto);
	    }

	    return fotoOpt.get();
	}

	
	@Transactional
	public void atualizar(Long idProduto, MultipartFile file) throws IOException {
	    if (file == null || file.isEmpty()) {
	        throw new IllegalArgumentException("Nenhum arquivo enviado.");
	    }

	    Produto produto = produtoRepository.findById(idProduto)
	            .orElseThrow(() -> new NotFoundException("Produto não encontrado com ID: " + idProduto));

	    Optional<Foto> fotoExistente = fotoRepository.findByProduto(produto);

	    try {
	        if (fotoExistente.isPresent()) {
	            Foto foto = fotoExistente.get();
	            foto.setNome(file.getOriginalFilename());
	            foto.setTipo(file.getContentType());
	            foto.setDados(file.getBytes());
	            fotoRepository.save(foto);
	        } else {
	            inserir(produto, file);
	        
	    } 
	    }catch (Exception excecao) {
	        throw new RuntimeException("Erro ao atualizar a foto do produto: " + excecao.getMessage(), excecao);//Falha no banco de dados
	    }
	}

	@Transactional
	public void deletar(Long id) {
		if (!fotoRepository.existsById(id)) {
            throw new NotFoundException(
                    "Foto com ID " + id + " não encontrada para exclusão.");
            
        } 
		
		fotoRepository.deleteById(id);
		
	}

    @Transactional
    public void deletarPorIdProduto(Long idProduto) {
        if (fotoRepository.existsByProdutoId(idProduto)) {
            fotoRepository.deleteByProdutoId(idProduto);
        }
    }

}
