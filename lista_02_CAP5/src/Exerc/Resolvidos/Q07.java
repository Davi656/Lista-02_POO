package Exerc.Resolvidos;

public class Q07 {
    public static void main(String[] args) {
        System.out.println("=== 8 primeiros termos da sequência de Fibonacci ===");

        int num1 = 0, num2 = 1;
        System.out.print(num1 + " " + num2 + " ");

        for (int i = 3; i <= 8; i++) {
            int res = num1 + num2;
            System.out.print(res + " ");
            num1 = num2;
            num2 = res;
        }
        System.out.println();
    }
}
