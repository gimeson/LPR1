import java.util.Scanner;

public class Matriz2x3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int linhas = 2;
        int colunas = 3;

        double[][] matriz = new double[linhas][colunas];

        // Entrada dos valores
        System.out.println("Digite 6 valores:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print("Valor [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextDouble();
            }
        }

        // Exibir matriz
        System.out.println("\nValores armazenados:");
        for (int i = 0; i < linhas; i++) {
            System.out.print("| ");
            for (int j = 0; j < colunas; j++) {
                System.out.printf("%8.2f ", matriz[i][j]);
            }
            System.out.println("|");
        }

        sc.close();
    }
}