import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int Valor;
        double resultado=0;

        System.out.println("Coloque o número de denominadores");
        Valor = sc.nextInt();

        if (Valor <= 0){
            System.out.println("O número deve ser maior que zero");
        }
        else {
            for (int d=1; d<= Valor; d++){
                if (d % 2 ==0) {
                    resultado = resultado - (double) 1 / d;
                }
                else {
                    resultado=resultado+(double)1 / d;
                }
            }
            System.out.println("resultado = " + resultado);
        }

    }
}
