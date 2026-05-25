package modular;

import java.util.Scanner;

public class Fermat {

    public static long calcular(long base, long expoente, long modulo) {
        long resultado = 1;
        base = base % modulo;
        while (expoente > 0) {
            if (expoente % 2 == 1) {
                resultado = (resultado * base) % modulo;
            }
            expoente = expoente / 2;
            base = (base * base) % modulo;
        }
        return resultado;
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a base: ");
        long base = sc.nextLong();
        System.out.print("Digite o expoente: ");
        long expoente = sc.nextLong();
        System.out.print("Digite o módulo: ");
        long modulo = sc.nextLong();
        System.out.println(base + "^" + expoente + " mod " + modulo + " = " + calcular(base, expoente, modulo));
    }
}