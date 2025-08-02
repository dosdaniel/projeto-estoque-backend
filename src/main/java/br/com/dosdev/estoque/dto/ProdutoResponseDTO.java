package br.com.dosdev.estoque.dto;

import br.com.dosdev.estoque.model.StatusProduto;

import java.math.BigDecimal;

public record ProdutoResponseDTO(long id, String nome, String descricao, BigDecimal precoCusto, BigDecimal precoVenda, Integer quantidadeEstoque, StatusProduto status, CategoriaDTO categoria) {
}
