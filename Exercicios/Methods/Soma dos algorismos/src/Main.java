import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numb = scanner.nextInt();

        System.out.println("A soma dos algorismos desse número é " + somaAlgorismos(numb));

        scanner.close();
    }
    static int somaAlgorismos(int numb){
        int soma = 0;
        while(numb>0){
            soma += numb % 10;
            numb/=10;
        }
        return soma;
    }
}
