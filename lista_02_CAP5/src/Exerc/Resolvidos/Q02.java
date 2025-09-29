package Exerc.Resolvidos;

import java.util.Scanner;

public class Q02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de N: ");
        int n = sc.nextInt();

        double e = 1;

        for (int i = 1; i <= n; i++) {
            double fat = 1;
            for (int j = 1; j <= i; j++) {
                fat *= j;
            }
            e += 1 / fat;
        }

        System.out.printf("Valor de E: %.6f%n", e);
        sc.close();
    }
}
