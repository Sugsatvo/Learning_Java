import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Verificador de numeros primos");
        System.out.print("Digite um numero: ");
        int numb = scanner.nextInt();

        if (ehPrimo(numb)) {
            System.out.printf("%d é primo", numb);
        }
        else {
            System.out.printf("%d não é primo", numb);
        }
        scanner.close();
    }

    static boolean ehPrimo(int numb){
        boolean verificado = false;
        int quantidadeDeDivisao = 0;
            for (int i = 2; i <= numb; i++) {
                if (numb % i == 0) {
                    quantidadeDeDivisao++;
                    break;
                }
            }
        if (quantidadeDeDivisao == 1){
            verificado = true;
        }
        return verificado;
    }
}