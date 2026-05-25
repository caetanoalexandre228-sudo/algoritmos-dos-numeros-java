package euclides;

import java.util.Scanner;

public class AlgoritmoEuclides {

    public static int calcular(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int a = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int b = sc.nextInt();
        System.out.println("MDC pelo Algoritmo de Euclides(" + a + ", " + b + ") = " + calcular(a, b));
    }
}