import java.util.Scanner;

public class MultiplicaMatriz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int linhas = 3;
        int colunas = 4;

        double[][] matriz = new double[linhas][colunas];
        double[][] resultado = new double[linhas][colunas];

        // Entrada dos 12 valores
        System.out.println("Digite os 12 valores da matriz 3x4:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        // Constante multiplicativa
        System.out.print("\nDigite a constante multiplicativa: ");
        double constante = sc.nextDouble();

        // Multiplicação
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                resultado[i][j] = matriz[i][j] * constante;
            }
        }

        // Exibir matriz original
        System.out.println("\nMatriz original:");
        imprimirMatriz(matriz, linhas, colunas);

        // Exibir matriz resultante
        System.out.println("\nMatriz multiplicada:");
        imprimirMatriz(resultado, linhas, colunas);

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