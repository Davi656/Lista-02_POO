package Exerc.Resolvidos;
import java.util.Scanner;
import java.util.Arrays;

public class Q07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Questão 07: Ordenar A, B, C conforme I ===");
        System.out.print("Digite A: "); double A = sc.nextDouble();
        System.out.print("Digite B: "); double B = sc.nextDouble();
        System.out.print("Digite C: "); double C = sc.nextDouble();
        System.out.print("Digite I (1, 2 ou 3): "); int I = sc.nextInt();

        double[] nums = {A, B, C};

        if (I == 1) { // crescente
            Arrays.sort(nums);
            System.out.println("Ordem crescente: " + nums[0] + " - " + nums[1] + " - " + nums[2]);
        } else if (I == 2) { // decrescente
            Arrays.sort(nums);
            System.out.println("Ordem decrescente: " + nums[2] + " - " + nums[1] + " - " + nums[0]);
        } else if (I == 3) { // maior no meio
            double maior = Math.max(A, Math.max(B, C));
            if (A == maior) System.out.println("Ordem desejada: " + B + " - " + A + " - " + C);
            else if (B == maior) System.out.println("Ordem desejada: " + A + " - " + B + " - " + C);
            else System.out.println("Ordem desejada: " + A + " - " + C + " - " + B);
        } else System.out.println("I inválido!");

        sc.close();
    }
}
