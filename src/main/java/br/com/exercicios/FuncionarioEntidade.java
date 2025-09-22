package br.com.exercicios;

import java.math.BigDecimal;

public class FuncionarioEntidade extends Desenvolvedor implements Identificavel<String> {
    private final String id;
    public FuncionarioEntidade(String id, String nome, BigDecimal salario) { super(nome, salario); this.id = id; }
    @Override public String getId() { return id; }
}
