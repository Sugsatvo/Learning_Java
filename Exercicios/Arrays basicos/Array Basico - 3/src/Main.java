import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Peça ao usuário pra definir o tamanho de um array de inteiros
        // , depois peça ele preencher cada posição uma por uma (usando um loop)
        // , e por fim imprima todos os valores digitados.

        Scanner scanner = new Scanner(System.in);
        int[] numbs;

        System.out.print("Digite o valor do tamanho do array: ");
        int tamanho = scanner.nextInt();

        numbs = new int[tamanho];

        for (int i = 0; i < tamanho; i++){
            System.out.println("Digite o valor da posição " + i);
            numbs[i] = scanner.nextInt();
        }
        for (int numb : numbs){
            System.out.println(numb);
        }

        scanner.close();
    }
}
