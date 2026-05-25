package euler;

import java.util.Scanner;

public class TotienteEuler {

    public static int calcular(int n) {
        int resultado = 0;
        for (int i = 1; i <= n; i++) {
            if (mdc(i, n) == 1) {
                resultado++;
            }
        }
        return resultado;
    }

    private static int mdc(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        System.out.println("φ(" + n + ") = " + calcular(n));
    }
}