import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Peça ao usuário um número
        // e verifique se esse número existe dentro de um array já definido no código.
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int[] numbs;
        numbs = new int[6];

        boolean acertou = false;
        for (int i = 0; i < numbs.length; i++) {
            numbs[i] = random.nextInt(1, 61);
        }

        for (int numb : numbs) {
            System.out.println(numb);

        }
        System.out.println("Tente adivinhar um numero entre 1 e 60");
        do {
            System.out.print("\nDe seu palpite: ");
            int palpite = scanner.nextInt();

            for (int i = 0; i < numbs.length; i++) {
                if (numbs[i] == palpite) {
                    acertou = true;
                }
                if (palpite > numbs[i]) {
                    System.out.printf("O %d° valor da array é menor que %d \n", i + 1, palpite);

                } else if (palpite < numbs[i]) {
                    System.out.printf("O %d° valor da array é maior que %d \n", i + 1, palpite);

                } else {
                    System.out.println("Parabens você acerto!!");
                    break;
                }
            }

        } while (!acertou);

        scanner.close();
    }
}
