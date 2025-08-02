package br.com.dosdev.estoque.repository;

import br.com.dosdev.estoque.model.Produto;
import br.com.dosdev.estoque.model.StatusProduto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    boolean existsByCategoria_IdCategoriaAndStatus(long idCategoria, StatusProduto status);
}
