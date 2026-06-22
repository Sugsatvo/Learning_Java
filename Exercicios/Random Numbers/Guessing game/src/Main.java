import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){

        int tentativa;
        int numeroDeTentativas = 0;
        System.out.println("Jogo de Adivinhar o número");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Escolha o valor minimo: ");
        int numMin = scanner.nextInt();

        System.out.print("Escolha o valor maximo: ");
        int numMax = scanner.nextInt();

        Random random = new Random();
        int valorAleatorio = random.nextInt(numMin, numMax + 1);


        do{
            System.out.printf("\nAdivinhe o Numero entre %d e %d: ", numMin, numMax);
            tentativa = scanner.nextInt();
            if (tentativa < valorAleatorio){
                System.out.println("Muito Baixo\n");
            }
            else{
                System.out.println("Muito alto");
            }
            numeroDeTentativas++;
        }while(tentativa != valorAleatorio);

        System.out.printf("Parabens você acertou o numero após %d tentativa/s", numeroDeTentativas);

        scanner.close();


    }
}
