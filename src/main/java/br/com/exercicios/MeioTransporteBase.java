package br.com.exercicios;

public abstract class MeioTransporteBase implements IMeioTransporte {
    protected int velocidade;     // km/h
    protected final int vmax;

    protected MeioTransporteBase(int vmax) { this.vmax = vmax; }

    public void acelerar(int delta) {
        if (delta <= 0) throw new IllegalArgumentException("Delta de aceleração deve ser > 0");
        velocidade = Math.min(vmax, velocidade + delta);
    }
    public void frear(int delta) {
        if (delta <= 0) throw new IllegalArgumentException("Delta de frenagem deve ser > 0");
        velocidade = Math.max(0, velocidade - delta);
    }
    public int getVelocidade() { return velocidade; }
}
