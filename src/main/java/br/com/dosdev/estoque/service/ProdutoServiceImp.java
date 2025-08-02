package br.com.dosdev.estoque.service;

import br.com.dosdev.estoque.dto.ProdutoResponseDTO;
import br.com.dosdev.estoque.mapper.ProdutoMapper;
import br.com.dosdev.estoque.model.Categoria;
import br.com.dosdev.estoque.model.Produto;
import br.com.dosdev.estoque.model.StatusProduto;
import br.com.dosdev.estoque.repository.CategoriaRepository;
import br.com.dosdev.estoque.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProdutoServiceImp implements ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public ProdutoResponseDTO criarProduto(Produto produto) {

        Long idCategoria = produto.getCategoria().getIdCategoria();
        Categoria categoria = categoriaRepository.findById(idCategoria).orElseThrow(() -> new RuntimeException("Categoria nao encontrada"));

        produto.setCategoria(categoria);

        Produto produtoSalvo = produtoRepository.save(produto);

        return ProdutoMapper.toDTO(produtoSalvo);
    }

    @Override
    public Optional<Produto> findById(Long id) {
        return produtoRepository.findById(id);
    }

    @Override
    public Optional<ProdutoResponseDTO> findDtoById(Long id) {
        return produtoRepository.findById(id).map(ProdutoMapper::toDTO);
    }

    @Override
    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }

    @Override
    public List<ProdutoResponseDTO> findDtoAll() {
        return produtoRepository.findAll().stream().map(ProdutoMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public Produto deleteById(Long id) {
        Produto produto = this.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        produto.setStatus(StatusProduto.INATIVO);

        return produtoRepository.save(produto);
    }

    @Override
    public ProdutoResponseDTO update(Long id, Produto produto) {
        Produto produtoAtual = produtoRepository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado."));

        Long idNovaCategoria = produto.getCategoria().getIdCategoria();
        Categoria novaCategoria = categoriaRepository.findById(idNovaCategoria).orElseThrow(() -> new RuntimeException("Categoria nao encontrada"));

        produtoAtual.setNome(produto.getNome());
        produtoAtual.setDescricao(produto.getDescricao());
        produtoAtual.setPrecoCusto(produto.getPrecoCusto());
        produtoAtual.setPrecoVenda(produto.getPrecoVenda());
        produtoAtual.setQuantidadeEstoque(produto.getQuantidadeEstoque());
        produtoAtual.setStatus(StatusProduto.ATIVO);
        produtoAtual.setCategoria(novaCategoria);

        Produto produtoSalvo = produtoRepository.save(produtoAtual);

        return ProdutoMapper.toDTO(produtoSalvo);
    }
}
