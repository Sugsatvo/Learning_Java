import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Crie um array de 5 nomes (Strings).
        // Peça ao usuário pra digitar um número de 0 a 4,
        // e imprima o nome que está naquela posição.

        String[] nomes = {"Gustavo","Jamily","Magali","Lourival","Jorge"};

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um numero de 0-4: ");
        int posicao = scanner.nextInt();

            System.out.println(nomes[posicao]);
        scanner.close();
    }
}
