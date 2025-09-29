package Exerc.Propostos;

import java.util.Scanner;

public class Q04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Estatística de Acidentes de Trânsito ===");

        int maiorAcid = 0, cidMaior = 0, menorAcid = 0, cidMenor = 0;
        int somaVeiculos = 0, somaAcid = 0, contAcid = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.printf("Cidade %d\n", i);
            System.out.print("Digite o código da cidade: ");
            int cod = sc.nextInt();
            System.out.print("Número de veículos de passeio: ");
            int veiculos = sc.nextInt();
            System.out.print("Número de acidentes com vítimas: ");
            int acidentes = sc.nextInt();

            if (i == 1) {
                maiorAcid = menorAcid = acidentes;
                cidMaior = cidMenor = cod;
            } else {
                if (acidentes > maiorAcid) {
                    maiorAcid = acidentes;
                    cidMaior = cod;
                }
                if (acidentes < menorAcid) {
                    menorAcid = acidentes;
                    cidMenor = cod;
                }
            }

            somaVeiculos += veiculos;

            if (veiculos < 2000) {
                somaAcid += acidentes;
                contAcid++;
            }
        }

        System.out.printf("Maior índice de acidentes: %d (Cidade %d)%n", maiorAcid, cidMaior);
        System.out.printf("Menor índice de acidentes: %d (Cidade %d)%n", menorAcid, cidMenor);
        System.out.printf("Média de veículos nas 5 cidades: %.2f%n", somaVeiculos / 5.0);

        if (contAcid == 0) {
            System.out.println("Não há cidades com menos de 2000 veículos.");
        } else {
            System.out.printf("Média de acidentes em cidades com menos de 2000 veículos: %.2f%n", somaAcid / (double)contAcid);
        }

        sc.close();
    }
}
