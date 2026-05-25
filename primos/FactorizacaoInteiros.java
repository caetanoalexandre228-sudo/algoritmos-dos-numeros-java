package primos;

import java.util.Scanner;

public class FactorizacaoInteiros {

    public static void fatorizar(int n) {
        System.out.print("Fatores primos de " + n + ": ");
        for (int i = 2; i <= n; i++) {
            while (n % i == 0) {
                System.out.print(i + " ");
                n = n / i;
            }
        }
        System.out.println();
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int n = sc.nextInt();
        fatorizar(n);
    }
}