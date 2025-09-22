package br.com.exercicios;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Produto {
    private String nome;
    private BigDecimal preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, BigDecimal preco, int quantidadeEmEstoque) {
        setNome(nome);
        setPreco(preco);
        setQuantidadeEmEstoque(quantidadeEmEstoque);
    }

    public String getNome() { return nome; }
    public BigDecimal getPreco() { return preco; }
    public int getQuantidadeEmEstoque() { return quantidadeEmEstoque; }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome não pode ser nulo/vazio");
        this.nome = nome.trim();
    }

    public void setPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Preço não pode ser negativo");
        this.preco = preco.setScale(2, RoundingMode.HALF_EVEN);
    }

    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque < 0)
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    /** Exercício 2 — 0% a 50% (inclusive). */
    public void aplicarDesconto(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 50)
            throw new DescontoInvalidoException("Desconto deve estar entre 0% e 50%");
        BigDecimal fator = BigDecimal.ONE.subtract(BigDecimal.valueOf(porcentagem / 100.0));
        setPreco(this.preco.multiply(fator));
    }

    @Override public String toString() {
        return "Produto{" + nome + ", preço=" + preco + ", estoque=" + quantidadeEmEstoque + "}";
    }
}
