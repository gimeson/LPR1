import java.util.Scanner;

public class MultiplicaNaMesmaMatriz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int linhas = 3;
        int colunas = 4;

        double[][] matriz = new double[linhas][colunas];

        // Entrada dos 12 valores
        System.out.println("Digite os 12 valores da matriz 3x4:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        // Exibir matriz original
        System.out.println("\nMatriz original:");
        imprimirMatriz(matriz, linhas, colunas);

        // Ler constante multiplicativa
        System.out.print("\nDigite a constante multiplicativa: ");
        double constante = sc.nextDouble();

        // Multiplicação na própria matriz
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                matriz[i][j] *= constante;
            }
        }

        // Exibir matriz modificada
        System.out.println("\nMatriz após multiplicação:");
        imprimirMatriz(matriz, linhas, colunas);

        sc.close();
    }

    // Método para imprimir matriz formatada
    public static void imprimirMatriz(double[][] m, int linhas, int colunas) {
        for (int i = 0; i < linhas; i++) {
            System.out.print("| ");
            for (int j = 0; j < colunas; j++) {
                System.out.printf("%8.2f ", m[i][j]);
            }
            System.out.println("|");
        }
    }
}