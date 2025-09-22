package br.com.exercicios;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Dinheiro(BigDecimal valor, Moeda moeda) {
    public Dinheiro {
        Objects.requireNonNull(valor, "valor");
        Objects.requireNonNull(moeda, "moeda");
        if (valor.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Valor negativo");
    }
    public Dinheiro arred() { return new Dinheiro(valor.setScale(2, RoundingMode.HALF_EVEN), moeda); }
    public Dinheiro multiplicar(BigDecimal fator) { return new Dinheiro(valor.multiply(fator), moeda).arred(); }
    public Dinheiro menos(BigDecimal desconto) {
        BigDecimal v = valor.subtract(desconto);
        if (v.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("Resultado negativo");
        return new Dinheiro(v, moeda).arred();
    }
    public enum Moeda { BRL, USD, EUR }
}
