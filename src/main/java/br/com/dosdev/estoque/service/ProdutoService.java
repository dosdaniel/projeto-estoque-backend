package br.com.dosdev.estoque.service;

import br.com.dosdev.estoque.dto.ProdutoResponseDTO;
import br.com.dosdev.estoque.model.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoService {

    ProdutoResponseDTO criarProduto(Produto produto);

    Optional<Produto> findById(Long id);

    Optional<ProdutoResponseDTO> findDtoById(Long id);

    List<Produto> findAll();

    List<ProdutoResponseDTO> findDtoAll();

    Produto deleteById(Long id);

    ProdutoResponseDTO update(Long id, Produto produto);
}
