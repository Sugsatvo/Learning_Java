import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Crie um array de números e conte quantos são pares.

        int[] numbs;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite quantos valores você quer que o array contenha: ");
        int valores = scanner.nextInt();

        numbs = new int[valores];

        for (int i = 0; i < numbs.length; i++){
            System.out.println("Digite os valores: ");
            numbs[i] = scanner.nextInt();
        }

        int numbPar = 0;
        int numbImpar = 0;

        for (int numb : numbs){
            if (numb % 2 == 0){
                numbPar++;
            }
            else {
                numbImpar++;
            }
        }
        System.out.printf("Nesse array tem %d numeros pares, e %d numeros impares", numbPar, numbImpar);

        scanner.close();
    }
}
