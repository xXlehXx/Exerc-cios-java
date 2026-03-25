import java.util.Scanner;

public class exe1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        System.out.println("Digite 10 números");
        for (int i=1; i <= 10; i++ ){
            System.out.println("número" + i + ": ");
            double numero = sc.nextDouble();
            if (numero > 50){
                contador++;
            }
        }
        System.out.println("quantidade de números maiores que 50 é " + contador);
        sc.close();
    }
}
