import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n===== ALGORITMOS DOS NÚMEROS =====");
            System.out.println("1. Máximo Divisor Comum (método simples)");
            System.out.println("2. Algoritmo de Euclides");
            System.out.println("3. Teste de Primalidade");
            System.out.println("4. Fatorização de Inteiros");
            System.out.println("5. Congruência Modular");
            System.out.println("6. Pequeno Teorema de Fermat");
            System.out.println("7. Teorema Chinês do Resto");
            System.out.println("8. Função Totiente de Euler");
            System.out.println("9. Sistema RSA");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1 -> mdc.MaximoDivisorComum.executar();
                case 2 -> euclides.AlgoritmoEuclides.executar();
                case 3 -> primos.TestePrimalidade.executar();
                case 4 -> primos.FactorizacaoInteiros.executar();
                case 5 -> modular.Congruencia.executar();
                case 6 -> modular.Fermat.executar();
                case 7 -> modular.TeoremaChinesResto.executar();
                case 8 -> euler.TotienteEuler.executar();
                case 9 -> rsa.RSA.executar();
                case 0 -> System.out.println("A sair...");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}