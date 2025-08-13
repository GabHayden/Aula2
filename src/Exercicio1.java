import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] x = new int[5];
        int maior = Integer.MIN_VALUE, menor = Integer.MAX_VALUE;

        for (int i = 0; i < x.length; i++){
            System.out.println("Valor --> ");
            x[i] = sc.nextInt();
            //switch case igualdade if maior e menr

            if (x[i] > maior){
                maior = x[i];
            }
            if (x[i] < menor){
                menor=x[i];
            }
        }
        System.out.println("Maior valor= " + maior);
        System.out.println("menor valor= " + menor);
    }
}
