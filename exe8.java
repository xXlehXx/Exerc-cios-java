import java.util.Scanner;

public class exe8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maior = 0;
        int menor = 0;

        System.out.println("Digite 10 números inteiros:");

        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            int numeroAtual = scanner.nextInt();
            if (i == 0) {
                maior = numeroAtual;
                menor = numeroAtual;
            } else {

                if (numeroAtual > maior) {
                    maior = numeroAtual;
                }

                if (numeroAtual < menor) {
                    menor = numeroAtual;
                }
            }
        }

        System.out.println("\nO maior valor digitado foi: " + maior);
        System.out.println("O menor valor digitado foi: " + menor);

        scanner.close();
    }
}
