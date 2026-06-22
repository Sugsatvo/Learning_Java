import java.util.Scanner;

public class Main {
    public static void main() {

        //Crie um método que recebe um array de inteiros
        // e retorna o maior valor dele.

        Scanner scanner = new Scanner(System.in);

        int[] numbs;
        System.out.print("Digite quantos valores vão ter dentro do array: ");
        int size = scanner.nextInt();

        numbs = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.printf("Digite o valor do %d° array: ", i + 1);
            numbs[i] = scanner.nextInt();
        }
        System.out.println("O maior número desse array é " + maxNumb(numbs));

        System.out.println("A soma dos valores desse array é " + soma(numbs));
        scanner.close();

    }

    static int maxNumb(int... numbs) {
        int maxNumb = 0;
        for (int numb : numbs) {
            if (numb > maxNumb) {
                maxNumb = numb;
            }

        }
        return maxNumb;
    }
    static int soma(int... numbs){
        int soma = 0;
        for (int numb : numbs){
            soma+=numb;
        }
        return soma;
    }
}

