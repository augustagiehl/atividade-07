package br.com.exercicios;

public class Carro extends MeioTransporteBase {
    public Carro() { super(220); }
    @Override public void acelerar(int delta) { super.acelerar(delta * 2); } // carro responde mais
}
