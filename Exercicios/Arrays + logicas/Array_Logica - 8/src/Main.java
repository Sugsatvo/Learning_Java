import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Crie um array de Strings com alguns nomes.
        // Peça um nome ao usuário e
        // verifique se ele está dentro do array (ignorando maiúsculas/minúsculas).
        System.out.println("Adivinhe o nome escondido");
        boolean acertou = false;
        String[] names = {"Gustavo", "Jamily", "Magali" ,"Lourival", "Jorge"};

        Scanner scanner = new Scanner(System.in);

        do {
        System.out.print("Digite o seu palpite: ");
        String palpite = scanner.next();

        for (String name : names){
            if (name.equalsIgnoreCase(palpite)){
                acertou = true;
                break;
            }
        }
        if (!acertou){
            System.out.println("Palpite errado, tente novamente");
        }
    }while (!acertou);


        System.out.println("Parabens você acertou!!!");
        scanner.close();
    }
}
