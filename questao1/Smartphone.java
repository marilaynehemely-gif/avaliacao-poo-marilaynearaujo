package questao1;

/**
 * Avaliação N2 - Programação Orientada a Objetos
 * Professor: Luiz Mário Lustosa Pascoal
 * Aluno: Marilayne Araujo
 */

import java.util.Locale;

public class Smartphone {

    private String marca;
    private String modelo;
    private double precoTabela;
    private double descontoPercentual;

    public Smartphone(String marca, String modelo, double precoTabela, double descontoPercentual) {
        this.marca = marca;
        this.modelo = modelo;
        this.precoTabela = precoTabela;
        this.descontoPercentual = descontoPercentual;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double precoFinal() {
        return precoTabela - (precoTabela * descontoPercentual / 100);
    }

    public String ficha() {
        Locale br = Locale.forLanguageTag("pt-BR");
        String desconto;
        if (descontoPercentual == Math.floor(descontoPercentual)) {
            desconto = String.format(br, "%.0f", descontoPercentual);
        } else {
            desconto = String.format(br, "%.1f", descontoPercentual);
        }
        return String.format(br, "%s %s — de R$ %.2f por R$ %.2f (%s%% off)",
                marca, modelo, precoTabela, precoFinal(), desconto);
    }
}
