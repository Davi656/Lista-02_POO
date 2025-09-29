package Exerc.Resolvidos;

import java.util.Scanner;

public class Q04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int maior = 0, menor = 0, cidMaior = 0, cidMenor = 0;
        int somaVeiculos = 0, somaAcid = 0, contAcid = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Código da cidade: ");
           int cod = sc.nextInt();
            System.out.print("Número de veículos: ");
           int numVeic = sc.nextInt();
            System.out.print("Número de acidentes: ");
           int numAcid = sc.nextInt();

            if (i == 1) {
                maior = menor = numAcid;
                cidMaior = cidMenor = cod;
            } else {
                if (numAcid > maior) { maior = numAcid; cidMaior = cod; }
                if (numAcid < menor) { menor = numAcid; cidMenor = cod; }
            }

            somaVeiculos += numVeic;
            if (numVeic < 2000) {
                somaAcid += numAcid;
                contAcid++;
            }
        }

        System.out.println("Maior acidentes: " + maior + " (Cidade " + cidMaior + ")");
        System.out.println("Menor acidentes: " + menor + " (Cidade " + cidMenor + ")");
        System.out.println("Média de veículos: " + (somaVeiculos / 5.0));

        if (contAcid == 0) System.out.println("Nenhuma cidade com menos de 2000 veículos");
        else System.out.println("Média de acidentes (cidades <2000 veículos): " + (somaAcid / (double)contAcid));

        sc.close();
    }
}
