package br.com.dosdev.estoque.service;

import br.com.dosdev.estoque.model.Categoria;
import br.com.dosdev.estoque.model.StatusCategoria;
import br.com.dosdev.estoque.model.StatusProduto;
import br.com.dosdev.estoque.repository.CategoriaRepository;
import br.com.dosdev.estoque.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaServiceImp implements CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;
    @Autowired
    private ProdutoRepository produtoRepository;

    @Override
    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    @Override
    public Optional<Categoria> findById(Long id) {
        return categoriaRepository.findById(id);
    }

    @Override
    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }

    @Override
    public Categoria deleteById(Long id) {
        if(produtoRepository.existsByCategoria_IdCategoriaAndStatus(id, StatusProduto.ATIVO)){
            throw new RuntimeException("Não é possivel excluir uma categoria com produtos ativos!");
        }

        Categoria categoria = this.findById(id).orElseThrow(() -> new RuntimeException("Categoria nao encontrada"));

        categoria.setStatus(StatusCategoria.INATIVO);

        return this.save(categoria);
    }

    @Override
    public Categoria update(Long id, Categoria categoria) {
        Categoria categoriaAtual = categoriaRepository.findById(id).orElseThrow(() -> new RuntimeException("Categoria nao encontrada"));

        categoriaAtual.setNomeCategoria(categoria.getNomeCategoria());
        categoriaAtual.setStatus(StatusCategoria.ATIVO);

        return categoriaRepository.save(categoriaAtual);
    }
}
