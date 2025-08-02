package br.com.dosdev.estoque.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idCategoria;

    @Column(nullable = false, name = "nome_categoria")
    private String nomeCategoria;

    @Enumerated(EnumType.STRING)
    @Column()
    private StatusCategoria status = StatusCategoria.ATIVO;

    public Categoria() {

    }

    public Categoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }
}
