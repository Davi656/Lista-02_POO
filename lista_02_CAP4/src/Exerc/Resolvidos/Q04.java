package Exerc.Resolvidos;
import java.util.Scanner;

public class Q04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Questão 04: Ordem crescente ===");
        System.out.print("Digite o primeiro número: ");
        int n1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int n2 = sc.nextInt();
        System.out.print("Digite o terceiro número: ");
        int n3 = sc.nextInt();

        int menor, medio, maior;

        if (n1 < n2 && n1 < n3) {
            menor = n1;
            if (n2 < n3) { medio = n2; maior = n3; }
            else { medio = n3; maior = n2; }
        } else if (n2 < n1 && n2 < n3) {
            menor = n2;
            if (n1 < n3) { medio = n1; maior = n3; }
            else { medio = n3; maior = n1; }
        } else {
            menor = n3;
            if (n1 < n2) { medio = n1; maior = n2; }
            else { medio = n2; maior = n1; }
        }

        System.out.println("Ordem crescente: " + menor + " - " + medio + " - " + maior);
        sc.close();
    }
}
