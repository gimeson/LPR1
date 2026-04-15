import java.util.Scanner;

public class DeterminanteMatriz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        // Entrada da ordem da matriz
        do {
            System.out.print("Digite a ordem da matriz (max 10): ");
            n = sc.nextInt();
        } while (n <= 0 || n > 10);

        double[][] matriz = new double[n][n];

        // Entrada dos elementos
        System.out.println("Digite os elementos da matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        double det = calcularDeterminante(matriz, n);

        System.out.println("\nDeterminante = " + det);

        sc.close();
    }

    // Método usando eliminação de Gauss
    public static double calcularDeterminante(double[][] matriz, int n) {
        double[][] m = new double[n][n];

        // Copiar matriz original
        for (int i = 0; i < n; i++) {
            System.arraycopy(matriz[i], 0, m[i], 0, n);
        }

        double det = 1;

        for (int i = 0; i < n; i++) {

            // Procurar pivô diferente de zero
            if (m[i][i] == 0) {
                int troca = -1;
                for (int j = i + 1; j < n; j++) {
                    if (m[j][i] != 0) {
                        troca = j;
                        break;
                    }
                }

                // Se não encontrou pivô → determinante é 0
                if (troca == -1) {
                    return 0;
                }

                // Trocar linhas
                double[] temp = m[i];
                m[i] = m[troca];
                m[troca] = temp;

                det *= -1; // troca de linha muda o sinal
            }

            det *= m[i][i];

            // Zerando abaixo da diagonal
            for (int j = i + 1; j < n; j++) {
                double fator = m[j][i] / m[i][i];
                for (int k = i; k < n; k++) {
                    m[j][k] -= fator * m[i][k];
                }
            }
        }

        return det;
    }
}