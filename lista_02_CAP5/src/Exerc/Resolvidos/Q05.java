package Exerc.Resolvidos;

import java.util.Scanner;

public class Q05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Série S = -X² + X³ - X⁴ + X⁵ ... ===");
        System.out.print("Digite o número de termos: ");
        int n = sc.nextInt();
        System.out.print("Digite um valor positivo para X: ");
        double x = sc.nextDouble();

        double s = 0;
        int denominador = 1; 
        for (int i = 1; i <= n; i++) {
            long fat = 1;
            for (int j = 1; j <= denominador; j++) {
                fat *= j;
            }

            int expoente = i + 1;
            if (expoente % 2 == 0) { 
                s -= Math.pow(x, expoente) / fat;
            } else {
                s += Math.pow(x, expoente) / fat;
            }

           
            if (denominador == 4) denominador = -1;
            if (denominador == 1) denominador = 1;
            denominador = denominador > 0 ? denominador + 1 : denominador - 1;
        }

        System.out.printf("O valor da série S é %.6f%n", s);
        sc.close();
    }
}
