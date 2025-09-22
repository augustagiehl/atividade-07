package br.com.exercicios;

import java.math.BigDecimal;
import java.util.Objects;

public class Pedido {
    private final String cepDestino; // 8 dígitos
    private final BigDecimal subtotal;
    private CalculadoraFrete estrategia;

    public Pedido(String cepDestino, BigDecimal subtotal, CalculadoraFrete estrategia) {
        if (cepDestino == null || !cepDestino.matches("\\d{8}")) throw new CepInvalidoException("CEP inválido");
        if (subtotal == null || subtotal.signum() < 0) throw new IllegalArgumentException("Subtotal inválido");
        this.cepDestino = cepDestino; this.subtotal = subtotal; this.estrategia = Objects.requireNonNull(estrategia);
    }
    public String getCepDestino() { return cepDestino; }
    public BigDecimal getSubtotal() { return subtotal; }
    public void setEstrategia(CalculadoraFrete nova) { this.estrategia = Objects.requireNonNull(nova); }
    public BigDecimal calcularFrete() { return estrategia.calcular(this); }
}
