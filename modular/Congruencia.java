package modular;

import java.util.Scanner;

public class Congruencia {

    public static int calcular(int a, int m) {
        return ((a % m) + m) % m;
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o número a: ");
        int a = sc.nextInt();
        System.out.print("Digite o módulo m: ");
        int m = sc.nextInt();
        System.out.println(a + " mod " + m + " = " + calcular(a, m));
    }
}