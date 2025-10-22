package org.serratec.Projeto_Final_API.service;

import org.serratec.Projeto_Final_API.dto.ItemPedidoReponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemPedidoService {

    public static ItemPedidoReponseDTO getById(Long id) {
        return null;
    }

    public List<ItemPedidoReponseDTO> getItensByPedido(Long pedidoId) {
        return List.of();
    }
}
