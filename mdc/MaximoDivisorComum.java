package mdc;

import java.util.Scanner;

public class MaximoDivisorComum {

    // Calcula o MDC de forma simples
    public static int calcular(int a, int b) {
        int mdc = 1;
        for (int i = 1; i <= a && i <= b; i++) {
            if (a % i == 0 && b % i == 0) {
                mdc = i;
            }
        }
        return mdc;
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();
        System.out.println("MDC(" + a + ", " + b + ") = " + calcular(a, b));
    }
}
