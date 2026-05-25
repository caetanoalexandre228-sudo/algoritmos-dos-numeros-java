package rsa;

import java.util.Scanner;

public class RSA {

    private static boolean ehPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    private static int mdc(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    private static long potenciaMod(long base, long exp, long mod) {
        long resultado = 1;
        base = base % mod;
        while (exp > 0) {
            if (exp % 2 == 1) resultado = (resultado * base) % mod;
            exp = exp / 2;
            base = (base * base) % mod;
        }
        return resultado;
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número primo (p): ");
        int p = sc.nextInt();
        System.out.print("Digite o segundo número primo (q): ");
        int q = sc.nextInt();

        if (!ehPrimo(p) || !ehPrimo(q)) {
            System.out.println("Erro: os dois números precisam ser primos!");
            return;
        }

        int n = p * q;
        int phi = (p - 1) * (q - 1);

        int e = 2;
        while (e < phi && mdc(e, phi) != 1) e++;

        int d = 1;
        while ((d * e) % phi != 1) d++;

        System.out.println("\n--- Chaves geradas ---");
        System.out.println("Chave pública: (e=" + e + ", n=" + n + ")");
        System.out.println("Chave privada: (d=" + d + ", n=" + n + ")");

        System.out.print("\nDigite a mensagem (número menor que " + n + "): ");
        long mensagem = sc.nextLong();

        long cifrada = potenciaMod(mensagem, e, n);
        long decifrada = potenciaMod(cifrada, d, n);

        System.out.println("\n--- Resultado ---");
        System.out.println("Mensagem original:  " + mensagem);
        System.out.println("Mensagem cifrada:   " + cifrada);
        System.out.println("Mensagem decifrada: " + decifrada);
    }
}
