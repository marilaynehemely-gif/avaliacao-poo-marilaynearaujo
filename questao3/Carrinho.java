package questao3;

/**
 * Avaliação N2 - Programação Orientada a Objetos
 * Professor: Luiz Mário Lustosa Pascoal
 * Aluno: Marilayne Araujo
 */

import java.util.ArrayList;
import java.util.Locale;

public class Carrinho {

    private String cliente;
    private ArrayList<ItemCarrinho> itens;

    public Carrinho(String cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public String getCliente() {
        return cliente;
    }

    public void adicionarItem(ItemCarrinho item) {
        if (item != null) {
            itens.add(item);
        }
    }

    public double valorTotal() {
        double total = 0;
        for (ItemCarrinho item : itens) {
            total += item.subtotal();
        }
        return total;
    }

    public int quantidadeDeItens() {
        return itens.size();
    }

    public ItemCarrinho itemMaisCaro() {
        ItemCarrinho maisCaro = null;
        for (ItemCarrinho item : itens) {
            if (maisCaro == null || item.subtotal() > maisCaro.subtotal()) {
                maisCaro = item;
            }
        }
        return maisCaro;
    }

    public void imprimirCupom() {
        Locale br = Locale.forLanguageTag("pt-BR");
        System.out.println("===== CUPOM =====");
        System.out.println("Cliente: " + cliente);
        System.out.println("-----------------");
        for (ItemCarrinho item : itens) {
            System.out.println(String.format(br, "%s | Qtd: %d | Subtotal: R$ %.2f",
                    item.getProduto(), item.getQuantidade(), item.subtotal()));
        }
        System.out.println("-----------------");
        System.out.println(String.format(br, "TOTAL: R$ %.2f", valorTotal()));
    }
}
