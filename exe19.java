import java.util.Scanner;

public class exe19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] pontos = new int[10];
        
        System.out.println("Digite as pontuacoes das 10 partidas:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Partida " + (i + 1) + ": ");
            pontos[i] = sc.nextInt();
        }

        int maior = pontos[0];
        int recordesQuebrados = 0;
        boolean quedaBrusca = false;

        for (int i = 1; i < 10; i++) {
            if (pontos[i] > maior) {
                maior = pontos[i];
                recordesQuebrados++;
            }
            int diferenca = pontos[i - 1] - pontos[i];
            if (diferenca > 50) {
                quedaBrusca = true;
            }
        }

        System.out.println("\n--- Analise de Desempenho ---");
        System.out.println("Maior pontuacao: " + maior);
        System.out.println("Quantidade de recordes quebrados: " + recordesQuebrados);
        
        if (quedaBrusca) {
            System.out.println("Houve queda brusca: Sim");
        } else {
            System.out.println("Houve queda brusca: Nao");
        }

        sc.close();
    }
}
