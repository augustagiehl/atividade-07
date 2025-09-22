package br.com.exercicios;

import java.math.BigDecimal;
import java.util.regex.Pattern;

public class Pix extends FormaPagamento {
    private final String chave; // e-mail/telefone/CPF/aleatória (super simplificado)
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public Pix(String chave) { this.chave = chave; }

    @Override public void validarPagamento() {
        boolean ok = chave != null && (
                EMAIL.matcher(chave).matches()
             || chave.matches("\\d{11}")          // CPF (sem validação de dígito)
             || chave.matches("\\+?\\d{10,14}")   // telefone
             || chave.length() >= 20);            // chave aleatória
        if (!ok) throw new PagamentoInvalidoException("Chave Pix inválida");
    }

    @Override public void processarPagamento(BigDecimal valor) {
        validarPagamento();
        if (valor == null || valor.signum() <= 0) throw new PagamentoInvalidoException("Valor inválido");
        System.out.println("[Pix] Transferido R$ " + valor + " para " + chave);
    }
}
