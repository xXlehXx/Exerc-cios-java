import java.util.Scanner;

public class exe10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[8];
        System.out.println("Digite 8 números para formar um palíndromo");
        for(int i = 0; i<8; i++){
            System.out.println("Número "+ (1+i) +":");
            num[i] = sc.nextInt();
        }
        if(num[0] == num[7]){
            if(num[1] == num[6]){
                if(num[2] == num[5]){
                    if(num[3] == num[4]){
                        System.out.println("A sequẽncia é um palíndromo!");
                    }
                }
            }
        }
        else{
            System.out.println("A sequência não é um palíndromo");
        }
        sc.close();
    }
}
