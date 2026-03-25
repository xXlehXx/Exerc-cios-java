import java.util.Scanner;

public class exe16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[10];

        System.out.println("Digite 10 numeros inteiros:");
        for (int i = 0; i < 10; i++) {
            v[i] = sc.nextInt();
        }

        System.out.println("Informe o valor de X:");
        int x = sc.nextInt();

        System.out.println("Pares encontrados:");
        for (int i = 0; i < 10; i++) {
            for (int j = i + 1; j < 10; j++) {
                if (v[i] + v[j] == x) {
                    System.out.println(v[i] + " + " + v[j] + " = " + x);
                }
            }
        }

        sc.close();
    }
}
