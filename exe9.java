import java.util.Scanner;

public class exe9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[10];
        int contador = 0;
        double soma = 0;
        System.out.println("Digite 10 números");
        for(int i = 0; i < 10; i++){
            System.out.println("Número " + (i+1) + ": ");
            num[i] = sc.nextInt();
        }
        for(int i = 0; i<10; i++){
            soma = soma + num[i];
        }

        double media = soma / num.length;
        
        for(int i=0; i<10; i++){
            if(num[i] > media){
                contador++;
            }

        }
        System.out.println("Existem " + contador + " números acima da média de " + media +".");
        sc.close();
    }
}
