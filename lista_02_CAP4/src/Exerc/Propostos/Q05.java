package Exerc.Propostos;
import java.util.Scanner;

public class Q05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha uma operação com dois números:");
        System.out.print("Digite o primeiro número: ");
        double n1 = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double n2 = sc.nextDouble();

        System.out.println("\nOpções:");
        System.out.println("1 - Média entre os números");
        System.out.println("2 - Diferença do maior pelo menor");
        System.out.println("3 - Produto dos números");
        System.out.println("4 - Divisão do primeiro pelo segundo");
        System.out.print("Escolha uma opção: ");
        int opcao = sc.nextInt();

        switch(opcao) {
            case 1:
                System.out.println("A média entre os números é: " + (n1 + n2) / 2);
                break;
            case 2:
                System.out.println("A diferença entre o maior e o menor é: " + Math.abs(n1 - n2));
                break;
            case 3:
                System.out.println("O produto dos números é: " + (n1 * n2));
                break;
            case 4:
                if (n2 != 0) {
                    System.out.println("O resultado da divisão é: " + (n1 / n2));
                } else {
                    System.out.println("Erro! Não é possível dividir por zero.");
                }
                break;
            default:
                System.out.println("Opção inválida! Tente novamente.");
        }

        sc.close();
    }
}
