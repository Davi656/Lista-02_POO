package Exerc.Resolvidos;

import java.util.Scanner;

public class Q06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double SAL_MIN = 450.0;

        System.out.println("=== Folha de pagamento de 10 funcionários ===");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Código do funcionário: ");
            int codigo = sc.nextInt();
            System.out.print("Número de horas trabalhadas: ");
            int nht = sc.nextInt();
            System.out.print("Turno (M/V/N): ");
            String turno = sc.next().toUpperCase();
            while (!turno.equals("M") && !turno.equals("V") && !turno.equals("N")) {
                System.out.print("Turno inválido. Digite novamente (M/V/N): ");
                turno = sc.next().toUpperCase();
            }

            System.out.print("Categoria (G/O): ");
            String categoria = sc.next().toUpperCase();
            while (!categoria.equals("G") && !categoria.equals("O")) {
                System.out.print("Categoria inválida. Digite novamente (G/O): ");
                categoria = sc.next().toUpperCase();
            }

            double valorHora = 0;
            if (categoria.equals("G")) {
                valorHora = turno.equals("N") ? SAL_MIN * 0.18 : SAL_MIN * 0.15;
            } else {
                valorHora = turno.equals("N") ? SAL_MIN * 0.13 : SAL_MIN * 0.10;
            }

            double salarioInicial = nht * valorHora;
            double auxAlim = (salarioInicial <= 300) ? salarioInicial * 0.20 :
                             (salarioInicial < 600) ? salarioInicial * 0.15 :
                             salarioInicial * 0.05;

            double salarioFinal = salarioInicial + auxAlim;

            System.out.printf("Código: %d | Horas: %d | Valor/h: %.2f | Salário: %.2f | Auxílio: %.2f | Final: %.2f%n",
                    codigo, nht, valorHora, salarioInicial, auxAlim, salarioFinal);
        }

        sc.close();
    }
}
