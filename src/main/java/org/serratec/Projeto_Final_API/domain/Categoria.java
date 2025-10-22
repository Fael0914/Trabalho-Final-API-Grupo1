package org.serratec.Projeto_Final_API.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
public class Categoria {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da categoria é obrigatório")
    private String nome;

    @OneToMany(mappedBy = "categoria")
    private List<Produto> produtos;
}