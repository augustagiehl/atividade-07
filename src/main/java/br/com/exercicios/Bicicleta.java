package br.com.exercicios;

public class Bicicleta extends MeioTransporteBase {
    public Bicicleta() { super(60); }
    @Override public void frear(int delta) { super.frear(delta * 2); } // freio mais efetivo
}
