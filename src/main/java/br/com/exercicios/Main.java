package br.com.exercicios;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Exercício 1 e 2 — Produto + Desconto
        var p1 = new Produto("Teclado", new BigDecimal("199.90"), 10);
        System.out.println("Produto criado: " + p1);
        p1.setPreco(new BigDecimal("179.90"));
        p1.setQuantidadeEmEstoque(12);
        System.out.println("Após alterações válidas: " + p1);
        p1.aplicarDesconto(10);
        System.out.println("Após 10% de desconto: " + p1.getPreco());
        try {
            p1.aplicarDesconto(60);
        } catch (RuntimeException e) {
            System.out.println("[OK] Exceção de desconto inválido: " + e.getMessage());
        }
        try {
            new Produto("", new BigDecimal("1.00"), 1);
        } catch (IllegalArgumentException e) {
            System.out.println("[OK] Exceção de nome inválido: " + e.getMessage());
        }

        // Exercício 3 — Herança (Funcionários)
        List<Funcionario> equipe = List.of(
                new Gerente("Ana", new BigDecimal("15000")),
                new Desenvolvedor("Bruno", new BigDecimal("9000"))
        );
        equipe.forEach(f ->
            System.out.println(f.getNome() + " salário " + f.getSalario() + " → bônus " + f.calcularBonus())
        );

        // Exercício 4 — Polimorfismo com interface (Transportes)
        List<IMeioTransporte> frota = List.of(new Carro(), new Bicicleta(), new Trem());
        frota.forEach(m -> {
            try {
                m.acelerar(10);
                m.frear(5);
                if (m instanceof Trem) { // provocar erro de frenagem
                    m.frear(20);
                }
            } catch (Exception ex) {
                System.out.println("[Transporte] Exceção: " + ex.getMessage());
            }
            System.out.println(m.getClass().getSimpleName() + " velocidade=" + m.getVelocidade());
        });

        // Exercício 5 — Abstração (Pagamentos)
        var cartao = new CartaoCredito("4539578763621486"); // Luhn válido (exemplo)
        var boleto = new Boleto("23793381286007700005321000012345678901234567".substring(0,44)); // 44 dígitos
        var pix    = new Pix("cliente@example.com");
        cartao.processarPagamento(new BigDecimal("120.50"));
        boleto.processarPagamento(new BigDecimal("89.90"));
        pix.processarPagamento(new BigDecimal("15.00"));
        try { new Pix("xxx").processarPagamento(new BigDecimal("10")); }
        catch (PagamentoInvalidoException e) { System.out.println("[OK] Pix inválido: " + e.getMessage()); }

        // Exercício 6 — Imutabilidade (Carrinho)
        var prodA = new Produto("Mouse", new BigDecimal("100.00"), 50);
        var prodB = new Produto("Headset", new BigDecimal("300.00"), 20);
        var item1 = new ItemCarrinho(prodA, 2, new Dinheiro(new BigDecimal("100.00"), Dinheiro.Moeda.BRL));
        var item2 = new ItemCarrinho(prodB, 1, new Dinheiro(new BigDecimal("300.00"), Dinheiro.Moeda.BRL));
        var carrinho = new Carrinho(new ArrayList<>()).adicionar(item1).adicionar(item2);
        System.out.println("Total antes: " + carrinho.total(Dinheiro.Moeda.BRL).valor());
        var comCupom = carrinho.aplicarCupomPercentual(30);
        System.out.println("Total após 30%: " + comCupom.total(Dinheiro.Moeda.BRL).valor());
        try { carrinho.aplicarCupomPercentual(40); }
        catch (IllegalArgumentException e) { System.out.println("[OK] Cupom inválido: " + e.getMessage()); }

        // Exercício 7 — Repositório Genérico
        IRepository<ProdutoEntidade, Long> repoProd = new InMemoryRepository<>();
        repoProd.salvar(new ProdutoEntidade(1L, "Cabo USB", new BigDecimal("29.90"), 100));
        System.out.println("Repo produtos: " + repoProd.listarTodos().size());
        repoProd.remover(1L);
        try { repoProd.remover(2L); }
        catch (EntidadeNaoEncontradaException e) { System.out.println("[OK] Remoção inexistente: " + e.getMessage()); }

        // Exercício 8 — Strategy de frete
        var pedido = new Pedido("01311000", new BigDecimal("250.00"), Fretes.SEDEX);
        System.out.println("Frete SEDEX: " + pedido.calcularFrete());
        pedido.setEstrategia(Fretes.PAC);
        System.out.println("Frete PAC:   " + pedido.calcularFrete());
        pedido.setEstrategia(Fretes.promocionalFreteGratisAcima(new BigDecimal("200")));
        System.out.println("Frete Promo (>=200): " + pedido.calcularFrete());

        System.out.println("\n✔ Demonstração concluída.");
    }
}
