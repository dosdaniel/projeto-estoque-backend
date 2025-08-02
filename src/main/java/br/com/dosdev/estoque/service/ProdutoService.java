package br.com.dosdev.estoque.service;

import br.com.dosdev.estoque.model.Produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoService {

    Produto save(Produto produto);

    Optional<Produto> findById(Long id);

    List<Produto> findAll();

    Produto deleteById(Long id);

    Produto update(Long id, Produto produto);
}
