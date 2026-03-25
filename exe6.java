import java.util.Scanner;

public class exe6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 10 números: ");
        int[] num = new int[10];
        for(int i = 0; i < 10; i++){
            System.out.println("Número " + (i+1) + ": ");
            num[i] = sc.nextInt();
        }
        for(int i = 0; i < 10; i++){
            for(int j = i+1; j<10; j++){
                if(num[i] == num[j]){
                    System.out.println("Existem números repetidos!");
                    sc.close();
                    return;
                }
            }
        }
        System.out.println("Não existem números repetidos!");
        sc.close();
    }
}
