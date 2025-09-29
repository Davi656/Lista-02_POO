package Exerc.Propostos;

import java.util.Scanner;

public class Q02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Cálculo da Série E ===");
        System.out.print("Digite um número inteiro positivo N: ");
        int n = sc.nextInt();

        double e = 1.0;

        for (int i = 1; i <= n; i++) {
            double fat = 1;
            for (int j = 1; j <= i; j++) {
                fat *= j;
            }
            e += 1 / fat;
        }

        System.out.printf("O valor da série E até %d termos é: %.6f%n", n, e);
        sc.close();
    }
}
