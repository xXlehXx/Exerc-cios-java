import java.util.Scanner;

public class exe4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador = 0;
        System.out.println("Digite 10 números");
        for(int i = 0; i<10; i++){
            System.out.println("Número " + (i+1) + ": ");
            int num = sc.nextInt();
            if(num%3 == 0){
                contador++;
            }
        }
        System.out.println("Os 10 números contém "+ contador + " múltiplos de 3.");
        sc.close();
    }
}
