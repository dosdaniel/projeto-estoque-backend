package br.com.dosdev.estoque.service;

import br.com.dosdev.estoque.model.Produto;
import br.com.dosdev.estoque.model.StatusProduto;
import br.com.dosdev.estoque.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoServiceImp implements ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Override
    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    @Override
    public Optional<Produto> findById(Long id) {
        return produtoRepository.findById(id);
    }

    @Override
    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    @Override
    public Produto deleteById(Long id) {
        Produto produto = this.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        produto.setStatus(StatusProduto.INATIVO);

        return this.save(produto);
    }

    @Override
    public Produto update(Long id, Produto produto) {
        Produto produtoAtual = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        produtoAtual.setNome(produto.getNome());
        produtoAtual.setDescricao(produto.getDescricao());
        produtoAtual.setPrecoCusto(produto.getPrecoCusto());
        produtoAtual.setPrecoVenda(produto.getPrecoVenda());
        produtoAtual.setStatus(StatusProduto.ATIVO);

        return produtoRepository.save(produtoAtual);
    }
}
