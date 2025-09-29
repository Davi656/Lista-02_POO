package Exerc.Resolvidos;

import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int qtdeMenores18 = 0, tot80kg = 0;
        double somaAltura = 0;

        System.out.println("=== Campeonato de Futebol ===");

        for (int time = 1; time <= 5; time++) {
            double somaIdadeTime = 0;

            for (int jogador = 1; jogador <= 11; jogador++) {
                System.out.printf("Time %d, Jogador %d - Idade: ", time, jogador);
                int idade = sc.nextInt();
                System.out.print("Peso (kg): ");
                double peso = sc.nextDouble();
                System.out.print("Altura (m): ");
                double altura = sc.nextDouble();

                if (idade < 18) qtdeMenores18++;
                somaIdadeTime += idade;
                somaAltura += altura;
                if (peso > 80) tot80kg++;
            }

            System.out.printf("Média de idade do Time %d: %.2f%n", time, somaIdadeTime / 11);
        }

        System.out.println("Quantidade de jogadores menores de 18 anos: " + qtdeMenores18);
        System.out.printf("Média de altura de todos os jogadores: %.2f%n", somaAltura / 55);
        System.out.printf("Porcentagem de jogadores acima de 80kg: %.2f%%\n", tot80kg * 100.0 / 55);

        sc.close();
    }
}
