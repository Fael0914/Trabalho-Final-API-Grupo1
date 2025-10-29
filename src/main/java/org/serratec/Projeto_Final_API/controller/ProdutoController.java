package org.serratec.Projeto_Final_API.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.serratec.Projeto_Final_API.domain.Foto;
import org.serratec.Projeto_Final_API.dto.MovimentacaoEstoqueDTO;
import org.serratec.Projeto_Final_API.dto.ProdutoRequestDTO;
import org.serratec.Projeto_Final_API.dto.ProdutoResponseDTO;
import org.serratec.Projeto_Final_API.service.FotoService;
import org.serratec.Projeto_Final_API.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private FotoService fotoService;
    
    @GetMapping
    public ResponseEntity<List<ProdutoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(produtoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> listarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }
    @GetMapping("/{id}/foto")
	public ResponseEntity<byte[]> buscarFoto(@PathVariable Long id) {
		Foto foto = fotoService.buscarPorIdProduto(id);
		HttpHeaders headers = new HttpHeaders();
		headers.add("content-type", foto.getTipo());
		headers.add("content-length", String.valueOf(foto.getDados().length));
		return new ResponseEntity<>(foto.getDados(), headers, HttpStatus.OK);
	}

	@Transactional
    @PostMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<ProdutoResponseDTO> salvar(@RequestPart ("produto") @Valid ProdutoRequestDTO produtoRequestDTO,
    		@RequestPart (value = "foto", required = false) MultipartFile file) throws IOException  {// nao é mais obrigatprio mandar foto pq o required esta falso, mas precisa mandar pelo formData
        // Se a validação falhar, o @ControllerAdvice tratará o erro
        // e este código nem será executado.
        ProdutoResponseDTO produtoSalvo = produtoService.salvar(produtoRequestDTO, file);
        return ResponseEntity.ok(produtoSalvo);
    }
	
	
	@PutMapping(value = "/{id}/foto", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<Void> atualizarFoto(@PathVariable Long id,
	                                          @RequestPart("foto") MultipartFile file) throws IOException {
	    fotoService.atualizar(id, file);
	    return ResponseEntity.noContent().build();
	}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        produtoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

	@DeleteMapping("/{id}/foto")
	  public ResponseEntity<Void> deletarFoto(@PathVariable Long id) {
        fotoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponseDTO> editar(@PathVariable Long id, @RequestBody @Valid ProdutoRequestDTO produtoRequestDTO) {
        return ResponseEntity.ok(produtoService.editar(id, produtoRequestDTO));
    }

    @GetMapping("/{id}/estoque")
    public ResponseEntity<Map<String, Integer>> consultarEstoque(@PathVariable Long id) {
        Integer estoque = produtoService.consultarEstoque(id);
        return ResponseEntity.ok(Map.of("estoque", estoque));
    }

    @PatchMapping("/{id}/estoque/entrada")
    public ResponseEntity<ProdutoResponseDTO> entradaEstoque(@PathVariable Long id,
                                                             @Valid @RequestBody MovimentacaoEstoqueDTO dto) {
        produtoService.entradaEstoque(id, dto.getQuantidade());
        return ResponseEntity.ok(produtoService.buscarPorId(id));
    }

    @PatchMapping("/{id}/estoque/saida")
    public ResponseEntity<ProdutoResponseDTO> saidaEstoque(@PathVariable Long id,
                                                           @Valid @RequestBody MovimentacaoEstoqueDTO dto) {

        produtoService.saidaEstoque(id, dto.getQuantidade());
        ProdutoResponseDTO produtoAtualizado = produtoService.buscarPorId(id);
        return ResponseEntity.ok(produtoAtualizado);
    }

}