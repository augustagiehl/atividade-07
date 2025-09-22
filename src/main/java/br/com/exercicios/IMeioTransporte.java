package br.com.exercicios;

public interface IMeioTransporte {
    void acelerar(int delta);  // km/h a adicionar
    void frear(int delta);     // km/h a reduzir
    int getVelocidade();
}
