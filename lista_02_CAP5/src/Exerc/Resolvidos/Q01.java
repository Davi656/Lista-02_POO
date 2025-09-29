package Exerc.Resolvidos;

import java.util.Scanner;

public class Q01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o ano atual: ");
        int anoAtual = sc.nextInt();

        double salario = 1000;
        double percentual = 0.015; // 1,5%
        double novoSalario = salario + salario * percentual;

        for (int ano = 2007; ano <= anoAtual; ano++) {
            percentual *= 2;
            novoSalario += novoSalario * percentual;
        }

        System.out.printf("Salário atual: R$ %.2f%n", novoSalario);
        sc.close();
    }
}
