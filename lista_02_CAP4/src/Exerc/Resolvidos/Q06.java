package Exerc.Resolvidos;
import java.util.Scanner;

public class Q06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Questão 06: Par ou ímpar ===");
        System.out.print("Digite um número inteiro: ");
        int n = sc.nextInt();

        if (n % 2 == 0) System.out.println(n + " é PAR.");
        else System.out.println(n + " é ÍMPAR.");

        sc.close();
    }
}
