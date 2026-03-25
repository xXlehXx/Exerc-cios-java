import java.util.Scanner;

public class exe3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vetor = new int[6];
        System.out.println("Digite 6 números");
        for(int i=0; i<6; i++){
            System.out.println("Número " + (i+1) + ": ");
            vetor[i] = sc.nextInt();
        }
        for(int i=0; i<6;i++){
            if(vetor[i] == 0){
                System.out.println("Há 0 entre esses números");
                break;
            }
            else{
                System.out.println("Todos os números são diferentes de 0");
                break;
            }
        }
        sc.close();
    }
}
