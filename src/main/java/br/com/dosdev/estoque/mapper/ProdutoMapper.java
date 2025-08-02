package br.com.dosdev.estoque.mapper;

import br.com.dosdev.estoque.dto.CategoriaDTO;
import br.com.dosdev.estoque.dto.ProdutoResponseDTO;
import br.com.dosdev.estoque.model.Produto;

public class ProdutoMapper {

    public static ProdutoResponseDTO toDTO(Produto produto) {
        if (produto == null) {
            return null;
        }

        CategoriaDTO categoriaDTO = null;
        if (produto.getCategoria() != null) {
            categoriaDTO = new CategoriaDTO(
                    produto.getCategoria().getIdCategoria(),
                    produto.getCategoria().getNomeCategoria()
            );
        }

        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPrecoCusto(),
                produto.getPrecoVenda(),
                produto.getQuantidadeEstoque(),
                produto.getStatus(),
                categoriaDTO
        );
    }
}
