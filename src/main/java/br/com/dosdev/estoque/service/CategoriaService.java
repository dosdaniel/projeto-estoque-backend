package br.com.dosdev.estoque.service;

import br.com.dosdev.estoque.model.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaService {

    Categoria save(Categoria categoria);

    Optional<Categoria> findById(Long id);

    List<Categoria> findAll();

    Categoria deleteById(Long id);

    Categoria update(Long id, Categoria categoria);
}
