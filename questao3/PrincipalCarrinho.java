package questao3;

/**
 * Avaliação N2 - Programação Orientada a Objetos
 * Professor: Luiz Mário Lustosa Pascoal
 * Aluno: Marilayne Araujo
 */

import java.util.Locale;

public class PrincipalCarrinho {

    public static void main(String[] args) {
        Locale br = Locale.forLanguageTag("pt-BR");

        Carrinho carrinho = new Carrinho("Carlos Henrique");

        carrinho.adicionarItem(new ItemCarrinho("Arroz 5kg", 2, 27.90));
        carrinho.adicionarItem(new ItemCarrinho("Café 500g", 3, 18.50));
        carrinho.adicionarItem(new ItemCarrinho("Leite 1L", 12, 5.49));
        carrinho.adicionarItem(new ItemCarrinho("Detergente", 4, 2.99));

        carrinho.imprimirCupom();

        System.out.println();
        System.out.println("Quantidade de itens: " + carrinho.quantidadeDeItens());
        System.out.println(String.format(br, "Valor total: R$ %.2f", carrinho.valorTotal()));
        System.out.println("Item mais caro: " + carrinho.itemMaisCaro().getProduto());
    }
}
