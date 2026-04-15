import java.util.Scanner;

public class MatrizNomes {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int linhas = 2;
        int colunas = 3;

        String[][] nomes = new String[linhas][colunas];

        // Entrada dos nomes
        System.out.println("Digite 6 nomes:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print("Nome [" + i + "][" + j + "]: ");
                nomes[i][j] = sc.nextLine();
            }
        }

        // Exibir matriz de nomes
        System.out.println("\nNomes armazenados:");
        for (int i = 0; i < linhas; i++) {
            System.out.print("| ");
            for (int j = 0; j < colunas; j++) {
                System.out.printf("%-15s ", nomes[i][j]);
            }
            System.out.println("|");
        }

        sc.close();
    }
}