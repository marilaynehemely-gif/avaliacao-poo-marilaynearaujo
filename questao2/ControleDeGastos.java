package questao2;

/**
 * Avaliação N2 - Programação Orientada a Objetos
 * Professor: Luiz Mário Lustosa Pascoal
 * Aluno: Marilayne Araujo
 */

import java.util.ArrayList;
import java.util.Locale;

public class ControleDeGastos {

    private String titular;
    private ArrayList<Double> gastos;

    public ControleDeGastos(String titular) {
        this.titular = titular;
        this.gastos = new ArrayList<>();
    }

    public String getTitular() {
        return titular;
    }

    public void registrarGasto(double valor) {
        if (valor > 0) {
            gastos.add(valor);
        }
    }

    public double totalGasto() {
        double total = 0;
        for (double g : gastos) {
            total += g;
        }
        return total;
    }

    public double mediaGasto() {
        if (quantidade() == 0) {
            return 0;
        }
        return totalGasto() / quantidade();
    }

    public double maiorGasto() {
        double maior = 0;
        for (double g : gastos) {
            if (g > maior) {
                maior = g;
            }
        }
        return maior;
    }

    public int quantidade() {
        return gastos.size();
    }

    public String listarGastos() {
        Locale br = Locale.forLanguageTag("pt-BR");
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (double g : gastos) {
            sb.append(String.format(br, "%d) R$ %.2f%n", i, g));
            i++;
        }
        return sb.toString();
    }
}
