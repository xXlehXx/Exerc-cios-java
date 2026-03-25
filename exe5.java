import java.util.Scanner;

public class exe5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[5];
        System.out.println("Digite 5 números");
        for(int i = 0; i<5; i++){
            System.out.println("Número " + (i+1) + ": ");
            num[i] = sc.nextInt();
        }
        for(int i=0; i<5; i++){
            if(num[i]<0){
                System.out.println("Há números negativos");
                break;
            }
            else{
                System.out.println("Todos os números são positivos");
                break;
            }
        }
        sc.close();
    }
}
