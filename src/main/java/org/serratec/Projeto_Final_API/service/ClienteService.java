package org.serratec.Projeto_Final_API.service;

import java.util.List;
import java.util.Optional;

import org.serratec.Projeto_Final_API.domain.Cliente;
import org.serratec.Projeto_Final_API.domain.Endereco;
import org.serratec.Projeto_Final_API.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EmailService emailService; // 👈 injetando o serviço de e-mail

    private static final String URL_VIACEP = "https://viacep.com.br/ws/";

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public Cliente salvar(Cliente cliente) {
        if (clienteRepository.existsByCpf(cliente.getCpf())) {
            throw new RuntimeException("CPF já cadastrado.");
        }

        if (clienteRepository.existsByEmail(cliente.getEmail())) {
            throw new RuntimeException("E-mail já cadastrado.");
        }

        preencherEnderecoViaCep(cliente);
        Cliente salvo = clienteRepository.save(cliente);

        // ✉️ Envia e-mail após cadastro
        emailService.enviarEmail(
            salvo.getEmail(),
            "Cadastro realizado com sucesso",
            "Olá " + salvo.getNome() + ",\n\nSeu cadastro foi realizado com sucesso!"
        );

        return salvo;
    }

    public Cliente atualizar(Long id, Cliente clienteAtualizado) {
        Cliente clienteExistente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado."));

        clienteExistente.setNome(clienteAtualizado.getNome());
        clienteExistente.setCpf(clienteAtualizado.getCpf());
        clienteExistente.setEmail(clienteAtualizado.getEmail());
        clienteExistente.setTelefone(clienteAtualizado.getTelefone());
        clienteExistente.setEndereco(clienteAtualizado.getEndereco());

        preencherEnderecoViaCep(clienteExistente);
        Cliente atualizado = clienteRepository.save(clienteExistente);

        // ✉️ Envia e-mail após atualização
        emailService.enviarEmail(
            atualizado.getEmail(),
            "Cadastro atualizado",
            "Olá " + atualizado.getNome() + ",\n\nSeus dados foram atualizados com sucesso!"
        );

        return atualizado;
    }

    public void deletar(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RuntimeException("Cliente não encontrado para exclusão.");
        }
        clienteRepository.deleteById(id);
    }

    private void preencherEnderecoViaCep(Cliente cliente) {
        if (cliente.getEndereco() == null || cliente.getEndereco().getCep() == null) {
            throw new RuntimeException("CEP não informado.");
        }

        String cep = cliente.getEndereco().getCep();
        String url = URL_VIACEP + cep + "/json/";

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<EnderecoResponse> response = restTemplate.getForEntity(url, EnderecoResponse.class);

        if (response.getBody() != null) {
            Endereco endereco = new Endereco();
            endereco.setCep(cep);
            endereco.setLogradouro(response.getBody().getLogradouro());
            endereco.setBairro(response.getBody().getBairro());
            endereco.setLocalidade(response.getBody().getLocalidade());
            endereco.setUf(response.getBody().getUf());
            cliente.setEndereco(endereco);
        }
    }

    private static class EnderecoResponse {
        private String logradouro;
        private String bairro;
        private String localidade;
        private String uf;

        public String getLogradouro() { return logradouro; }
        public String getBairro() { return bairro; }
        public String getLocalidade() { return localidade; }
        public String getUf() { return uf; }
    }
}
