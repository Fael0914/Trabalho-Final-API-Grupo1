package org.serratec.Projeto_Final_API.service;

import java.io.IOException;
import java.util.Optional;

import org.serratec.Projeto_Final_API.domain.Foto;
import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.repository.FotoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FotoService {

	@Autowired
	private FotoRepository fotoRepository;
	
	public Foto inserir(Produto produto, MultipartFile file) throws IOException {
		Foto foto = new Foto();
		foto.setNome(file.getName());
		foto.setTipo(file.getContentType());
		foto.setDados(file.getBytes());
		foto.setProduto(produto);
		return fotoRepository.save(foto);
	}
	
	@Transactional
	public Foto buscarPorIdProduto(Long idProduto) {
		Produto produto = new Produto();
		produto.setId(idProduto);
		Optional<Foto> fotoOpt = fotoRepository.findByProduto(produto);
		if (fotoOpt.isEmpty()) {
			return null;
		}
		return fotoOpt.get();
	}
	

}
