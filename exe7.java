import java.util.Scanner;

public class exe7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[10];
        int contador = 0;
        System.out.println("Digite 10 números");
        for(int i = 0; i<10; i++){
            System.out.println("número " + (i+1) + ": ");
            num[i] = sc.nextInt();
        }
        for (int i = 1; i<10; i++){
            if(num[0] == num[i]){
                contador++;
            }
        }
        System.out.println("existem " + contador + " números iguais ao primeiro");
        sc.close();
    }
}
