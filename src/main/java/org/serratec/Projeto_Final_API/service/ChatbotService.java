package org.serratec.Projeto_Final_API.service;

import org.serratec.Projeto_Final_API.domain.ItemPedido;
import org.springframework.stereotype.Service;
import java.util.List;

import org.serratec.Projeto_Final_API.repository.ProdutoRepository;
import org.serratec.Projeto_Final_API.repository.PedidoRepository;
import org.serratec.Projeto_Final_API.repository.ClienteRepository;

import org.serratec.Projeto_Final_API.domain.Produto;
import org.serratec.Projeto_Final_API.domain.Pedido;
import org.serratec.Projeto_Final_API.domain.Cliente;


@Service
public class ChatbotService {

    private final GeminiService geminiService;
    private final ProdutoRepository produtoRepository;
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    public ChatbotService(GeminiService geminiService,
                          ProdutoRepository produtoRepository,
                          PedidoRepository pedidoRepository,
                          ClienteRepository clienteRepository) {
        this.geminiService = geminiService;
        this.produtoRepository = produtoRepository;
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    /**
     * Responde a uma consulta do usuário, pré-carregando todo o contexto.
     */
    public String handleQuery(String query, Long customerId) {

        List<Produto> todosProdutos = produtoRepository.findAll();
        Cliente cliente = clienteRepository.findById(customerId).orElse(null);

        List<Pedido> pedidosDoCliente = pedidoRepository.findByClienteId(customerId);

        StringBuilder contextBuilder = new StringBuilder();
        contextBuilder.append("### Informações do Sistema (Contexto) ###\n");

        contextBuilder.append("\n== Produtos e Estoque ==\n");
        if (todosProdutos.isEmpty()) {
            contextBuilder.append("Nenhum produto cadastrado.\n");
        }
        for (Produto p : todosProdutos) {
            contextBuilder.append(String.format("- Nome: %s, Preço: R$%.2f, Estoque: %d\n",
                    p.getNome(), p.getPreco(), p.getQuantidadeEstoque()));
        }

        contextBuilder.append("\n== Dados do Cliente Logado ==\n");
        if (cliente != null) {
            contextBuilder.append(String.format("- Nome: %s, Email: %s\n",
                    cliente.getNome(), cliente.getEmail()));
        } else {
            contextBuilder.append("Cliente com ID " + customerId + " não encontrado.\n");
        }

        contextBuilder.append("\n== Pedidos do Cliente ==\n");
        if (pedidosDoCliente.isEmpty()) {
            contextBuilder.append("O cliente não possui pedidos.\n");
        }
        for (Pedido o : pedidosDoCliente) {
            contextBuilder.append(String.format("- ID Pedido: %d, Status: %s, Data: %s\n",
                    o.getId(), o.getStatus(), o.getItens()));

            List<ItemPedido> itensDoPedido = o.getItens();

            if (itensDoPedido == null || itensDoPedido.isEmpty()) {
                contextBuilder.append("    - (Pedido sem itens cadastrados)\n");
            } else {
                for (ItemPedido item : itensDoPedido) {
                    String nomeProduto = (item.getProduto() != null)
                            ? item.getProduto().getNome()
                            : "Produto não encontrado";

                    contextBuilder.append(String.format("    - Item: %s, Qtd: %d, Valor: R$%.2f\n",
                            nomeProduto,
                            item.getQuantidade(),
                            item.getValorVenda()
                    ));
                }
            }
        }
        contextBuilder.append("### Fim das Informações do Sistema ###\n");

        String contextData = contextBuilder.toString();

        String finalPrompt = String.format("""
            Você é um assistente de e-commerce.
            Responda a pergunta do usuário usando *exclusivamente* as 
            'Informações do Sistema (Contexto)' fornecidas abaixo.
            Seja direto e amigável. Não invente dados ou informações.

            %s 
            
            ---
            Pergunta do Usuário:
            %s
            """, contextData, query);

        return geminiService.generateContent(finalPrompt);
    }
}