import java.util.Scanner;

public class EstatisticasValores {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char continuar;

        do {

            int n;

            // Validação de N
            do {
                System.out.print("Digite a quantidade de valores (1 a 19): ");
                n = sc.nextInt();

                if (n <= 0 || n >= 20) {
                    System.out.println("Valor inválido! Deve ser positivo e menor que 20.\n");
                }

            } while (n <= 0 || n >= 20);

            double[] valores = new double[n];

            // Entrada dos valores
            for (int i = 0; i < n; i++) {
                System.out.print("Digite o valor " + (i + 1) + ": ");
                valores[i] = sc.nextDouble();
            }

            // Inicializações
            double maior = valores[0];
            double menor = valores[0];
            double soma = 0;
            int positivos = 0;
            int negativos = 0;

            // Processamento
            for (int i = 0; i < n; i++) {
                double v = valores[i];

                if (v > maior) maior = v;
                if (v < menor) menor = v;

                soma += v;

                if (v > 0) positivos++;
                else if (v < 0) negativos++;
            }

            double media = soma / n;
            double percPos = (positivos * 100.0) / n;
            double percNeg = (negativos * 100.0) / n;

            // Saída
            System.out.println("\n=== RESULTADOS ===");
            System.out.println("Maior valor: " + maior);
            System.out.println("Menor valor: " + menor);
            System.out.println("Soma: " + soma);
            System.out.println("Média: " + media);
            System.out.printf("%% Positivos: %.2f%%\n", percPos);
            System.out.printf("%% Negativos: %.2f%%\n", percNeg);

            // Perguntar se deseja repetir
            do {
                System.out.print("\nDeseja executar novamente? (S/N): ");
                continuar = sc.next().toUpperCase().charAt(0);

                if (continuar != 'S' && continuar != 'N') {
                    System.out.println("Resposta inválida! Digite apenas S ou N.");
                }

            } while (continuar != 'S' && continuar != 'N');

            System.out.println();

        } while (continuar == 'S');

        System.out.println("Programa encerrado.");
        sc.close();
    }
}