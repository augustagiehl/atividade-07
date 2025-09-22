package br.com.exercicios;

import java.math.BigDecimal;
import java.math.RoundingMode;

public abstract class Funcionario {
    protected String nome;
    protected BigDecimal salario;

    protected Funcionario(String nome, BigDecimal salario) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        if (salario == null || salario.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Salário deve ser positivo");
        this.nome = nome;
        this.salario = salario.setScale(2, RoundingMode.HALF_EVEN);
    }

    public String getNome() { return nome; }
    public BigDecimal getSalario() { return salario; }

    public abstract BigDecimal calcularBonus();
}
