import java.util.Scanner;

public class exe11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        int indiceMenor = 0; 

        System.out.println("Digite 10 números inteiros:");

        for (int i = 0; i < 10; i++) {
            System.out.print("Posição " + i + ": ");
            numeros[i] = sc.nextInt();
        }
        for (int i = 1; i < 10; i++) {
            if (numeros[i] < numeros[indiceMenor]) {
                indiceMenor = i; 
            }
        }
        System.out.println("\nO menor valor é: " + numeros[indiceMenor]);
        System.out.println("Ele foi encontrado na posição: " + indiceMenor);
        
        sc.close();
    }
}