package Exerc.Resolvidos;
import java.util.Scanner;
import java.util.Arrays;

public class Q05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Questão 05: Ordem decrescente ===");
        System.out.print("Digite três números em ordem crescente: ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        System.out.print("Digite um quarto número (fora de ordem): ");
        int n4 = sc.nextInt();

        int[] nums = {n1, n2, n3, n4};
        Arrays.sort(nums); // crescente
        System.out.println("Ordem decrescente: " + nums[3] + " - " + nums[2] + " - " + nums[1] + " - " + nums[0]);

        sc.close();
    }
}
