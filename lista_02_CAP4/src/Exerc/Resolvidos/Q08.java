package Exerc.Resolvidos;
import java.util.Scanner;

public class Q08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Questão 08: Menu ===");
        System.out.println("1 - Somar dois números");
        System.out.println("2 - Raiz quadrada de um número");
        System.out.print("Escolha a opção: ");
        int op = sc.nextInt();

        if (op == 1) {
            System.out.print("Digite o primeiro número: ");
            double n1 = sc.nextDouble();
            System.out.print("Digite o segundo número: ");
            double n2 = sc.nextDouble();
            System.out.println("A soma de " + n1 + " e " + n2 + " é " + (n1+n2));
        } else if (op == 2) {
            System.out.print("Digite um número: ");
            double n = sc.nextDouble();
            System.out.println("A raiz quadrada de " + n + " é " + Math.sqrt(n));
        } else System.out.println("Opção inválida!");

        sc.close();
    }
}
