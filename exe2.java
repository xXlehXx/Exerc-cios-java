import java.util.Scanner;

public class exe2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] lista = new int[8];
        System.out.println("Digite 8 números: ");
        for(int i = 0;i<8;i++){
            System.out.println("número " + (i+1) + ": ");
            lista[i] = sc.nextInt();
        }
        for(int i=0; i<8; i++){
            if(lista[i]>=10 && lista[i]<=30){
                System.out.println(lista[i]);
            }
        }
        
        sc.close();
    }
}
