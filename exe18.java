import java.util.Scanner;

public class exe18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] compras = new double[10];
        
        int acima100 = 0;
        double somaTotal = 0;
        boolean temSequencia = false;

        System.out.println("Digite os valores das 10 compras:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Compra " + (i + 1) + ": R$ ");
            compras[i] = sc.nextDouble();
            
            if (compras[i] > 100) {
                acima100++;
            }
            
            somaTotal += compras[i];
        }

        double media = somaTotal / 10;

        for (int i = 0; i < 8; i++) {
            if (compras[i] < compras[i + 1] && compras[i + 1] < compras[i + 2]) {
                temSequencia = true;
                break;
            }
        }

        System.out.println("\n--- Resumo de Vendas ---");
        System.out.println("Compras acima de R$ 100: " + acima100);
        System.out.println("Valor medio das compras: R$ " + media);
        System.out.println("Sequencia crescente encontrada: " + temSequencia);

        sc.close();
    }
}