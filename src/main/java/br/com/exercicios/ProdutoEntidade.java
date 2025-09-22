package br.com.exercicios;

import java.math.BigDecimal;

public class ProdutoEntidade extends Produto implements Identificavel<Long> {
    private final Long id;
    public ProdutoEntidade(Long id, String nome, BigDecimal preco, int qtd) { super(nome, preco, qtd); this.id = id; }
    @Override public Long getId() { return id; }
}
