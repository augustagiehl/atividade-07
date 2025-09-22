package br.com.exercicios;

import java.math.BigDecimal;

public class CartaoCredito extends FormaPagamento {
    private final String numero; // apenas dígitos

    public CartaoCredito(String numero) { this.numero = numero; }

    @Override public void validarPagamento() {
        if (numero == null || !numero.matches("\\d{13,19}") || !luhnOk(numero))
            throw new PagamentoInvalidoException("Cartão inválido");
    }

    @Override public void processarPagamento(BigDecimal valor) {
        validarPagamento();
        if (valor == null || valor.signum() <= 0) throw new PagamentoInvalidoException("Valor inválido");
        // simulação
        System.out.println("[Cartão] Autorizado R$ " + valor);
    }

    private boolean luhnOk(String s) {
        int sum = 0; boolean alt = false;
        for (int i = s.length()-1; i>=0; i--) {
            int n = s.charAt(i) - '0';
            if (alt) { n *= 2; if (n>9) n-=9; }
            sum += n; alt = !alt;
        }
        return sum % 10 == 0;
    }
}
