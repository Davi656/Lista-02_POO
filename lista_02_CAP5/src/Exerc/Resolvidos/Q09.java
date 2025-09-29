package Exerc.Resolvidos;
import java.util.Scanner;

public class Q09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int aprovados = 0, exame = 0, reprovados = 0;
        double somaClasse = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.print("Aluno " + i + " - Nota 1: ");
            double n1 = sc.nextDouble();
            System.out.print("Aluno " + i + " - Nota 2: ");
            double n2 = sc.nextDouble();

            double media = (n1 + n2) / 2;
            System.out.printf("Média do aluno %d: %.2f -> ", i, media);

            if (media <= 3) {
                System.out.println("Reprovado");
                reprovados++;
            } else if (media < 7) {
                System.out.println("Exame");
                exame++;
            } else {
                System.out.println("Aprovado");
                aprovados++;
            }

            somaClasse += media;
        }

        System.out.println("\nTotal de aprovados: " + aprovados);
        System.out.println("Total de exame: " + exame);
        System.out.println("Total de reprovados: " + reprovados);
        System.out.printf("Média da classe: %.2f%n", somaClasse / 6);
        sc.close();
    }
}
