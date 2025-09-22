package br.com.exercicios;

import java.math.BigDecimal;

public class Boleto extends FormaPagamento {
    private final String codigo; // simplificado

    public Boleto(String codigo) { this.codigo = codigo; }

    @Override public void validarPagamento() {
        if (codigo == null || !codigo.matches("\\d{44}"))
            throw new PagamentoInvalidoException("Boleto inválido (44 dígitos)");
    }

    @Override public void processarPagamento(BigDecimal valor) {
        validarPagamento();
        if (valor == null || valor.signum() <= 0) throw new PagamentoInvalidoException("Valor inválido");
        System.out.println("[Boleto] Registrado R$ " + valor + " (código " + codigo + ")");
    }
}
