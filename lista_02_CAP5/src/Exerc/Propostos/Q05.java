package Exerc.Propostos;

import java.util.Scanner;

public class Q05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Cálculo da Série Alternada ===");
        System.out.print("Digite o número de termos: ");
        int numTermos = sc.nextInt();
        System.out.print("Digite o valor de X: ");
        double x = sc.nextDouble();

        double s = 0;
        int den = 1;

        for (int i = 1; i <= numTermos; i++) {
            int fat = 1;
            for (int j = 1; j <= den; j++) fat *= j;

            int expoente = i + 1;
            if (expoente % 2 == 0) {
                s -= Math.pow(x, expoente) / fat;
            } else {
                s += Math.pow(x, expoente) / fat;
            }

            if (den == 4) den = -1;
            if (den == 1) den = 1;
            den = den == 1 ? 2 : den - 1;
        }

        System.out.printf("Valor da série: %.6f%n", s);
        sc.close();
    }
}
