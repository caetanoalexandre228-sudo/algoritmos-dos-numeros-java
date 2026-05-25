package modular;

import java.util.Scanner;

public class TeoremaChinesResto {

    public static int calcular(int[] restos, int[] modulos) {
        int M = 1;
        for (int m : modulos) {
            M *= m;
        }
        int resultado = 0;
        for (int i = 0; i < restos.length; i++) {
            int Mi = M / modulos[i];
            int inverso = 1;
            while ((Mi * inverso) % modulos[i] != 1) {
                inverso++;
            }
            resultado += restos[i] * Mi * inverso;
        }
        return resultado % M;
    }

    public static void executar() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Quantas congruências? ");
        int n = sc.nextInt();
        int[] restos = new int[n];
        int[] modulos = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Resto " + (i + 1) + ": ");
            restos[i] = sc.nextInt();
            System.out.print("Módulo " + (i + 1) + ": ");
            modulos[i] = sc.nextInt();
        }
        System.out.println("Resultado: " + calcular(restos, modulos));
    }
}