package br.com.exercicios;

public class Trem extends MeioTransporteBase {
    public Trem() { super(300); }
    @Override public void frear(int delta) {
        // trem freia devagar; impedir "tranco" exagerado
        if (delta > 10) throw new IllegalStateException("Frenagem de trem deve ser <= 10 km/h por operação");
        super.frear(delta);
    }
}
