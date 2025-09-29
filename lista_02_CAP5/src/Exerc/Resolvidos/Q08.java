package Exerc.Resolvidos;

import java.util.Scanner;

public class Q08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número de termos: ");
        int n = sc.nextInt();

        int num1 = 2, num2 = 7, num3 = 3;
        System.out.print(num1 + " " + num2 + " " + num3 + " ");
        int i = 4;

        while (i <= n) {
            num1 *= 2;
            System.out.print(num1 + " ");
            i++;
            if (i > n) break;

            num2 *= 3;
            System.out.print(num2 + " ");
            i++;
            if (i > n) break;

            num3 *= 4;
            System.out.print(num3 + " ");
            i++;
        }
        System.out.println();
        sc.close();
    }
}
