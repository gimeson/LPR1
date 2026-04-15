import java.util.Scanner;

public class MatrizTransposta {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m, n;

        // Entrada das dimensões
        do {
            System.out.print("Digite o número de linhas (max 10): ");
            m = sc.nextInt();
        } while (m <= 0 || m > 10);

        do {
            System.out.print("Digite o número de colunas (max 10): ");
            n = sc.nextInt();
        } while (n <= 0 || n > 10);

        double[][] matriz = new double[m][n];

        // Entrada dos elementos
        System.out.println("\nDigite os elementos da matriz:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        // Exibir matriz original
        System.out.println("\nMatriz original:");
        imprimirMatriz(matriz, m, n);

        // Calcular transposta
        double[][] transposta = new double[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                transposta[j][i] = matriz[i][j];
            }
        }

        // Exibir transposta
        System.out.println("\nMatriz transposta:");
        imprimirMatriz(transposta, n, m);

        sc.close();
    }

    // Método para imprimir matriz formatada
    public static void imprimirMatriz(double[][] matriz, int linhas, int colunas) {
        for (int i = 0; i < linhas; i++) {
            System.out.print("| ");
            for (int j = 0; j < colunas; j++) {
                System.out.printf("%8.2f ", matriz[i][j]);
            }
            System.out.println("|");
        }
    }
}