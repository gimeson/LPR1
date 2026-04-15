import java.util.Scanner;

public class MatrizInversa {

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
        System.out.println("\nDigite os elementos da matriz:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        // Exibir matriz original
        System.out.println("\nMatriz original:");
        imprimirMatriz(matriz);

        // Calcular inversa
        double[][] inversa = calcularInversa(matriz, n);

        if (inversa == null) {
            System.out.println("\nA matriz NÃO possui inversa (determinante = 0).");
        } else {
            System.out.println("\nMatriz inversa:");
            imprimirMatriz(inversa);
        }

        sc.close();
    }

    // Método para imprimir matriz formatada
    public static void imprimirMatriz(double[][] m) {
        int n = m.length;
        for (int i = 0; i < n; i++) {
            System.out.print("| ");
            for (int j = 0; j < n; j++) {
                System.out.printf("%8.2f ", m[i][j]);
            }
            System.out.println("|");
        }
    }

    // Método de Gauss-Jordan para inversa
    public static double[][] calcularInversa(double[][] matriz, int n) {

        double[][] m = new double[n][2 * n];

        // Monta matriz aumentada [A | I]
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = matriz[i][j];
            }
            for (int j = n; j < 2 * n; j++) {
                m[i][j] = (i == (j - n)) ? 1 : 0;
            }
        }

        // Gauss-Jordan
        for (int i = 0; i < n; i++) {

            // Verifica pivô
            if (m[i][i] == 0) {
                int troca = -1;
                for (int j = i + 1; j < n; j++) {
                    if (m[j][i] != 0) {
                        troca = j;
                        break;
                    }
                }

                if (troca == -1) {
                    return null; // Não tem inversa
                }

                // Troca linhas
                double[] temp = m[i];
                m[i] = m[troca];
                m[troca] = temp;
            }

            // Normaliza linha (faz pivô virar 1)
            double pivô = m[i][i];
            for (int j = 0; j < 2 * n; j++) {
                m[i][j] /= pivô;
            }

            // Zera os outros elementos da coluna
            for (int k = 0; k < n; k++) {
                if (k != i) {
                    double fator = m[k][i];
                    for (int j = 0; j < 2 * n; j++) {
                        m[k][j] -= fator * m[i][j];
                    }
                }
            }
        }

        // Extrai a inversa
        double[][] inversa = new double[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                inversa[i][j] = m[i][j + n];
            }
        }

        return inversa;
    }
}