package Exerc.Resolvidos;
import java.util.Scanner;

public class Q02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Questão 02: Média aritmética ===");
        System.out.print("Digite a primeira nota: ");
        double n1 = sc.nextDouble();
        System.out.print("Digite a segunda nota: ");
        double n2 = sc.nextDouble();
        System.out.print("Digite a terceira nota: ");
        double n3 = sc.nextDouble();

        double media = (n1 + n2 + n3) / 3;
        System.out.println("Média aritmética: " + media);

        if (media >= 0 && media < 3) System.out.println("Reprovado");
        else if (media >= 3 && media < 7) {
            System.out.println("Exame");
            double notaExame = 12 - media;
            System.out.println("Deve tirar nota " + notaExame + " para ser aprovado");
        } else if (media >= 7 && media <= 10) System.out.println("Aprovado");

        sc.close();
    }
}
