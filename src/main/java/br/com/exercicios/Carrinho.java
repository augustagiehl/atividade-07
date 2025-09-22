package br.com.exercicios;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

public final class Carrinho {
    private final List<ItemCarrinho> itens;

    public Carrinho(List<ItemCarrinho> itens) {
        this.itens = List.copyOf(itens); // imutável
    }
    public List<ItemCarrinho> itens() { return java.util.Collections.unmodifiableList(itens); }

    public Carrinho adicionar(ItemCarrinho item) {
        List<ItemCarrinho> nova = new ArrayList<>(itens);
        nova.add(item);
        return new Carrinho(nova);
    }

    public Carrinho removerPorProduto(String nomeProduto) {
        List<ItemCarrinho> nova = new ArrayList<>(itens);
        boolean removed = nova.removeIf(i -> i.produto().getNome().equalsIgnoreCase(nomeProduto));
        if (!removed) throw new NoSuchElementException("Item não encontrado: " + nomeProduto);
        return new Carrinho(nova);
    }

    /** Aplica cupom até 30% (arredondamento bancário). */
    public Carrinho aplicarCupomPercentual(double porcentagem) {
        if (porcentagem < 0 || porcentagem > 30) throw new IllegalArgumentException("Cupom até 30%");
        BigDecimal fator = BigDecimal.ONE.subtract(BigDecimal.valueOf(porcentagem / 100.0));
        List<ItemCarrinho> nova = new ArrayList<>();
        for (ItemCarrinho i : itens) {
            Dinheiro novoUnit = new Dinheiro(
                i.precoUnitario().valor().multiply(fator).setScale(2, RoundingMode.HALF_EVEN),
                i.precoUnitario().moeda()
            );
            nova.add(new ItemCarrinho(i.produto(), i.quantidade(), novoUnit));
        }
        return new Carrinho(nova);
    }

    public Dinheiro total(Dinheiro.Moeda moeda) {
        BigDecimal soma = BigDecimal.ZERO;
        for (ItemCarrinho i : itens) {
            if (i.precoUnitario().moeda() != moeda) throw new IllegalStateException("Moedas diferentes");
            soma = soma.add(i.subtotal().valor());
        }
        return new Dinheiro(soma.setScale(2, RoundingMode.HALF_EVEN), moeda);
    }
}
