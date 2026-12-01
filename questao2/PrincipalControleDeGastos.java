package questao2;

/**
 * Avaliação N2 - Programação Orientada a Objetos
 * Professor: Luiz Mário Lustosa Pascoal
 * Aluno: Marilayne Araujo
 */

import java.util.Locale;
import java.util.Scanner;

public class PrincipalControleDeGastos {

    public static void main(String[] args) {
        Locale br = Locale.forLanguageTag("pt-BR");
        Scanner sc = new Scanner(System.in);
        sc.useLocale(br);

        ControleDeGastos controle = new ControleDeGastos("Ana Beatriz");

        System.out.println("Controle de gastos de " + controle.getTitular());
        System.out.println("Digite os gastos (ex.: 189,90). Digite 0 ou negativo para encerrar.");

        while (true) {
            System.out.print("Gasto: R$ ");
            if (!sc.hasNext()) {
                break;
            }
            if (!sc.hasNextDouble()) {
                System.out.println("Valor inválido, use números com vírgula (ex.: 45,00).");
                sc.next();
                continue;
            }
            double valor = sc.nextDouble();
            if (valor <= 0) {
                break;
            }
            controle.registrarGasto(valor);
        }

        System.out.println();
        System.out.println("=== Gastos registrados ===");
        System.out.print(controle.listarGastos());
        System.out.println(String.format(br, "Quantidade: %d", controle.quantidade()));
        System.out.println(String.format(br, "Total gasto: R$ %.2f", controle.totalGasto()));
        System.out.println(String.format(br, "Média dos gastos: R$ %.2f", controle.mediaGasto()));
        System.out.println(String.format(br, "Maior gasto: R$ %.2f", controle.maiorGasto()));

        sc.close();
    }
}
