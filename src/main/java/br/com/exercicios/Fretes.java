package br.com.exercicios;

import java.math.BigDecimal;

public class Fretes {
    public static final CalculadoraFrete SEDEX = p -> taxaBasePorRegiao(p).add(new BigDecimal("15.90"));
    public static final CalculadoraFrete PAC   = p -> taxaBasePorRegiao(p).add(new BigDecimal("7.90"));
    public static final CalculadoraFrete RETIRADA_NA_LOJA = p -> BigDecimal.ZERO;

    public static CalculadoraFrete promocionalFreteGratisAcima(BigDecimal limite) {
        return p -> p.getSubtotal().compareTo(limite) >= 0 ? BigDecimal.ZERO : PAC.calcular(p);
    }

    static BigDecimal taxaBasePorRegiao(Pedido p) {
        String ddd = p.getCepDestino().substring(0, 2);
        return switch (ddd) {
            case "01","02","03","04" -> new BigDecimal("12.00"); // SP-região
            case "90","91","92","93" -> new BigDecimal("25.00"); // Norte
            default -> new BigDecimal("18.00");
        };
    }
}
