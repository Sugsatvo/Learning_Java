import java.util.Scanner;

public class Main {
    public static void main(){

        //Crie um sistema simples de cadastro:
        // um array de Strings com tamanho fixo (ex: 5 posições) pra guardar nomes.
        // Peça ao usuário pra cadastrar nomes um por um até o array ficar completo,
        // depois mostre todos os nomes cadastrados.

        Scanner scanner = new Scanner(System.in);
        String[] family;
        System.out.println("Cadastre sua familia");

        System.out.print("Quantas pessoas tem na sua familia? ");
        int size = scanner.nextInt();

        family = new String[size];

        for (int i = 0; i < size; i++){

            System.out.printf("Escreva o nome do seu %d familiar: ", i + 1);
            family[i] = scanner.next();
        }

        System.out.println("Foram cadastrados:");
        for (String name : family){
            System.out.println(name);
        }

        scanner.close();
    }
}
