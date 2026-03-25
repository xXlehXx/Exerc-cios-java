import java.util.Scanner;

public class exe14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vOriginal = new int[10];
        int[] vResultado = new int[10];
        System.out.println("Digite 10 números: ");

        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (1+i) + ":");
            vOriginal[i] = sc.nextInt();
        }

        vResultado[0] = vOriginal[0];

        for (int i = 1; i < 10; i++) {
            vResultado[i] = vOriginal[i] + vOriginal[i - 1];
        }

        for (int i = 0; i < 10; i++) {
            System.out.print(vResultado[i]);
        }

        sc.close();
    }
}
