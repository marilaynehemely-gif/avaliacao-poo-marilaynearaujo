package questao1;

/**
 * Avaliação N2 - Programação Orientada a Objetos
 * Professor: Luiz Mário Lustosa Pascoal
 * Aluno: Marilayne Araujo
 */

import java.util.ArrayList;

public class PrincipalSmartphone {

    public static void main(String[] args) {
        Smartphone s1 = new Smartphone("Apple", "iPhone 15", 5499.00, 8);
        Smartphone s2 = new Smartphone("Samsung", "Galaxy S24", 4999.00, 10);
        Smartphone s3 = new Smartphone("Motorola", "Edge 50", 2999.00, 15);

        ArrayList<Smartphone> smartphones = new ArrayList<>();
        smartphones.add(s1);
        smartphones.add(s2);
        smartphones.add(s3);

        System.out.println("=== Smartphones à venda ===");
        for (Smartphone s : smartphones) {
            System.out.println(s.ficha());
        }

        Smartphone maisBarato = smartphones.get(0);
        for (Smartphone s : smartphones) {
            if (s.precoFinal() < maisBarato.precoFinal()) {
                maisBarato = s;
            }
        }

        System.out.println();
        System.out.println("Menor preço final: " + maisBarato.getMarca() + " "
                + maisBarato.getModelo());
        System.out.println(maisBarato.ficha());
    }
}
