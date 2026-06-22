import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Crie um array de 10 números inteiros (pode ser fixo no código ou pedido ao usuário)
        // encontre o maior e o menor valor dele


         Scanner scanner = new Scanner(System.in);
         int[] numbs = new int[10];


        for (int i = 0; i < 10; i++){
            System.out.println("Digite o valor do Array: ");
            numbs[i] = scanner.nextInt();
        }

        int maxNumb = numbs[0];
        int minNumb = numbs[0];

        for (int i = 1; i < numbs.length; i++){
            if (maxNumb<numbs[i]){
                maxNumb = numbs[i];
            }

            if (minNumb > numbs[i]){
                minNumb = numbs[i];
            }
        }

        System.out.println("O valor minimo dessa array é " + minNumb);
        System.out.println("O valor maximo dessa array é " + maxNumb);

        scanner.close();
    }
}
