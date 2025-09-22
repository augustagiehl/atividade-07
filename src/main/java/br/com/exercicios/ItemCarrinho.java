package br.com.exercicios;

import java.util.Objects;

public record ItemCarrinho(Produto produto, int quantidade, Dinheiro precoUnitario) {
    public ItemCarrinho {
        Objects.requireNonNull(produto, "produto");
        Objects.requireNonNull(precoUnitario, "precoUnitario");
        if (quantidade <= 0) throw new IllegalArgumentException("Quantidade deve ser > 0");
    }
    public Dinheiro subtotal() {
        return new Dinheiro(precoUnitario.valor().multiply(java.math.BigDecimal.valueOf(quantidade)), precoUnitario.moeda()).arred();
    }
}
