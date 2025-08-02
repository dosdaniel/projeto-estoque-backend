package br.com.dosdev.estoque.model;

public enum StatusProduto {
    ATIVO("Ativo"),
    INATIVO("Inativo"),
    ESGOTADO("Esgotado");

    private final String descricao;

    StatusProduto(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
