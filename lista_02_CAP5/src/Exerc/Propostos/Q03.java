package Exerc.Propostos;

import java.util.Scanner;

public class Q03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Fatorial de N números ===");
        System.out.print("Quantos números deseja calcular o fatorial? ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.printf("Digite o número %d: ", i);
            int num = sc.nextInt();

            long fat = 1;
            for (int j = 1; j <= num; j++) {
                fat *= j;
            }

            System.out.printf("O fatorial de %d é: %d%n", num, fat);
        }

        sc.close();
    }
}
