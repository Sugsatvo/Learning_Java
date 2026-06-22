import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Crie um array de números e calcule a média de todos os valores.

        Scanner scanner = new Scanner(System.in);
        int[] numbs;
        System.out.print("Escreva quantos valores vai conter a array: ");
        int size = scanner.nextInt();
        double media;
        double soma = 0;
        numbs = new int[size];

        for (int i = 0; i < numbs.length; i++){
            System.out.print("Escreva os valores: ");
            numbs[i] = scanner.nextInt();
        }

        for (int numb : numbs){
            soma +=numb;
        }

        media = soma / size;

        System.out.printf("A media da array é %.1f" , media);
        scanner.close();

    }
}
