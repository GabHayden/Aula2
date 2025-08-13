
import java.util.Scanner;

public class aula2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Valor;
        int total=0;

        System.out.println("Escreva um númeor inteiro e primo");
        Valor = sc.nextInt();

        if (Valor <= 0){
            System.out.println("O valor deve ser positivo e inteiro");
        }
        else {
            for (int cont=2; cont < Valor; cont++){
                if (Valor%cont == 0) {
                    total++;
                    break;
                }
            }
            if (total == 0) {
                System.out.println("É primo");
            }
            else {
                System.out.println("Não é primo");
            }
        }

    }
}
