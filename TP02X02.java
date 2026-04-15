import java.util.Scanner;

public class ValoresPositivos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int quantidade = 10;
        double[] valores = new double[quantidade];

        // Entrada com validação
        for (int i = 0; i < quantidade; i++) {
            do {
                System.out.print("Digite o valor positivo " + (i + 1) + ": ");
                valores[i] = sc.nextDouble();

                if (valores[i] <= 0) {
                    System.out.println("Erro! Digite apenas valores positivos.\n");
                }

            } while (valores[i] <= 0);
        }

        // Inicialização
        double maior = valores[0];
        double soma = 0;

        // Processamento
        for (int i = 0; i < quantidade; i++) {
            if (valores[i] > maior) {
                maior = valores[i];
            }
            soma += valores[i];
        }

        double media = soma / quantidade;

        // Saída
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Maior valor: " + maior);
        System.out.println("Soma dos valores: " + soma);
        System.out.println("Média aritmética: " + media);

        sc.close();
    }
}