import java.util.Scanner;

public class exe17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] temp = new double[10];
        
        int acima80 = 0;
        int subiu = 0;
        double maiorQueda = 0;

        System.out.println("Digite as 10 temperaturas registradas:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Hora " + (i + 1) + ": ");
            temp[i] = sc.nextDouble();

            if (temp[i] > 80) {
                acima80++;
            }
        }

        for (int i = 1; i < 10; i++) {
            if (temp[i] > temp[i - 1]) {
                subiu++;
            }

            double quedaAtual = temp[i - 1] - temp[i];
            if (quedaAtual > maiorQueda) {
                maiorQueda = quedaAtual;
            }
        }

        System.out.println("\n--- Relatorio de Monitoramento ---");
        System.out.println("Vezes que ultrapassou 80 graus: " + acima80);
        System.out.println("Vezes que a temperatura subiu: " + subiu);
        System.out.println("Maior queda registrada: " + maiorQueda);

        sc.close();
    }
}