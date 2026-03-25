import java.util.Scanner;

public class exe15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[10];
        boolean encontrou = false;
        System.out.println("Digite 10 números");

        for (int i = 0; i < 10; i++) {
            System.out.println("Número " + (i+1) + ":");
            v[i] = sc.nextInt();
        }

        for (int i = 0; i < 8; i++) {
            if (v[i] < v[i + 1] && v[i + 1] < v[i + 2]) {
                encontrou = true;
                break;
            }
        }

        if (encontrou) {
            System.out.println("Existe uma sequencia crescente de pelo menos 3 numeros.");
        } else {
            System.out.println("Nao existe uma sequencia crescente de pelo menos 3 numeros.");
        }

        sc.close();
    }
}
