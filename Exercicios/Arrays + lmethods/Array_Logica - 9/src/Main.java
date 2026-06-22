import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Crie um método que recebe um array de inteiros
        // e retorna a soma de todos os valores.

        Scanner scanner = new Scanner(System.in);

        int[] numbs;
        System.out.print("Digite quantos valores vão ter dentro do array: ");
        int size = scanner.nextInt();

        numbs = new int[size];

        for (int i = 0; i < size; i++){
            System.out.printf("Digite o valor do %d° array: ", i + 1);
            numbs[i] = scanner.nextInt();
        }

        System.out.println("A soma dos valores desse array é " + soma(numbs));
        scanner.close();
    }
    static int soma(int... numbs){
        int soma = 0;
    for (int numb : numbs){
        soma+=numb;
    }
    return soma;
    }
}
