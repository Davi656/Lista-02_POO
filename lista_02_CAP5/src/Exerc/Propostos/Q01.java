package Exerc.Propostos;

import java.util.Scanner;

public class Q01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Cálculo de Aumento Salarial ===");
        System.out.print("Digite o ano atual: ");
        int anoAtual = sc.nextInt();

        double salario = 1000.0; 
        double percentual = 0.015; 
        salario += salario * percentual;

        for (int ano = 2007; ano <= anoAtual; ano++) {
            percentual *= 2; 
            salario += salario * percentual;
        }

        System.out.printf("O salário atual do funcionário em %d é: R$ %.2f%n", anoAtual, salario);
        sc.close();
    }
}
