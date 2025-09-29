package Exerc.Resolvidos;

import java.util.Scanner;

public class Q03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números serão lidos? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Digite o número: ");
            int num = sc.nextInt();
            int fat = 1;

            for (int j = 1; j <= num; j++) {
                fat *= j;
            }

            System.out.println("Fatorial: " + fat);
        }

        sc.close();
    }
}
