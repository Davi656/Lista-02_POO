package Exerc.Propostos;
import java.util.Scanner;

public class Q04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Vamos descobrir qual é o maior número entre três valores.");
        System.out.print("Digite o primeiro número: ");
        double n1 = sc.nextDouble();

        System.out.print("Digite o segundo número: ");
        double n2 = sc.nextDouble();

        System.out.print("Digite o terceiro número: ");
        double n3 = sc.nextDouble();

        double maior = n1;
        if (n2 > maior) maior = n2;
        if (n3 > maior) maior = n3;

        System.out.println("O maior número informado é: " + maior);

        sc.close();
    }
}
