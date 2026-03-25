import java.util.Scanner;

public class exe12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] original = new int[10];
        int[] resultado = new int[10];
        int posicaoAtual = 0;
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            original[i] = sc.nextInt();
        }
        for (int i = 0; i < 10; i++) {
            if (original[i] % 2 == 0) {
                resultado[posicaoAtual] = original[i];
                posicaoAtual++;
            }
        }
        for (int i = 0; i < 10; i++) {
            if (original[i] % 2 != 0) {
                resultado[posicaoAtual] = original[i];
                posicaoAtual++;
            }
        }
        System.out.println("\nVetor reorganizado:");
        for (int i = 0; i < 10; i++) {
            System.out.print(resultado[i] + " ");
        }

        sc.close();
    }
}