import java.util.Scanner;

public class exe20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] saldos = new double[10];
        
        int diasNegativos = 0;
        int contadorSequencia = 0;
        boolean teveSequenciaNegativa = false;

        System.out.println("Digite o saldo dos 10 dias:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Dia " + (i + 1) + ": ");
            saldos[i] = sc.nextDouble();

            if (saldos[i] < 0) {
                diasNegativos++;
                contadorSequencia++;
                if (contadorSequencia >= 3) {
                    teveSequenciaNegativa = true;
                }
            } else {
                contadorSequencia = 0;
            }
        }

        double maiorSaldo = saldos[0];
        for (int i = 1; i < 10; i++) {
            if (saldos[i] > maiorSaldo) {
                maiorSaldo = saldos[i];
            }
        }

        System.out.println("\n--- Analise de Saldo ---");
        System.out.println("Dias com saldo negativo: " + diasNegativos);
        System.out.println("Maior saldo atingido: " + maiorSaldo);
        
        if (teveSequenciaNegativa) {
            System.out.println("Ficou 3 dias consecutivos no negativo: Sim");
        } else {
            System.out.println("Ficou 3 dias consecutivos no negativo: Nao");
        }

        sc.close();
    }
}