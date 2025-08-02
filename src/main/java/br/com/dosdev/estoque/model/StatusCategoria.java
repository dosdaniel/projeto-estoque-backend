package br.com.dosdev.estoque.model;

public enum StatusCategoria {
    ATIVO("Ativo"),
    INATIVO("Inativo");

    private String descricao;

    private StatusCategoria(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
