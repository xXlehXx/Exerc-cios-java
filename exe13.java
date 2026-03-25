import java.util.Scanner;

public class exe13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (1+i) +": ");
            numeros[i] = sc.nextInt();
        }

        int moda = numeros[0];
        int maxRepeticoes = 0;

        for (int i = 0; i < 10; i++) {
            int contadorAtual = 0;
            
            
            for (int j = 0; j < 10; j++) {
                if (numeros[i] == numeros[j]) {
                    contadorAtual++;
                }
            }
            if (contadorAtual > maxRepeticoes) {
                maxRepeticoes = contadorAtual;
                moda = numeros[i];
            }
        }
        if (maxRepeticoes > 1) {
            System.out.println("\nO número que mais se repete é: " + moda);
            System.out.println("Ele apareceu " + maxRepeticoes + " vezes.");
        } else {
            System.out.println("\nNão há números repetidos (todos aparecem apenas 1 vez).");
        }

        sc.close();
    }
}
