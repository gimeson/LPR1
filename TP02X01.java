import java.util.Scanner;

public class SegundoMaiorQuePrimeiro {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double primeiro, segundo;

        // Entrada do primeiro valor
        System.out.print("Digite o primeiro valor: ");
        primeiro = sc.nextDouble();

        // Entrada e validação do segundo valor
        do {
            System.out.print("Digite o segundo valor (deve ser maior que o primeiro): ");
            segundo = sc.nextDouble();

            if (segundo <= primeiro) {
                System.out.println("Erro! O segundo valor deve ser maior que o primeiro.\n");
            }

        } while (segundo <= primeiro);

        // Resultado
        System.out.println("\nValores válidos informados:");
        System.out.println("Primeiro valor: " + primeiro);
        System.out.println("Segundo valor: " + segundo);

        sc.close();
    }
}