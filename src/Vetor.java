import java.util.Scanner;

public class Vetor {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int[] x = new int[5];

        // armazenar 5 valores recebidos
        for (int i = 0; i<x.length; i++) {
            System.out.println("Informe o valor ");
            x[i]= in.nextInt();
        }

        //Impressão dos valores do terminal
        for (int i = 0; i < x.length; i++) {
            System.out.println(x[i]);
        }

    }
}
