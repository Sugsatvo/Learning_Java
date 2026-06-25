import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Crie uma matriz int[][] 3x3 e preencha ela pedindo os 9 valores ao usuário.
        // Crie um método que recebe essa matriz e retorna true ou false,
        //  dizendo se ela é simétrica ou não — comparando cada posição [i][j] com a posição [j][i].
        //Na main, chame esse método e imprima "É simétrica!" ou "Não é simétrica.".

        int[][] matriz;
        matriz = new int[3][3];

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite um valor: ");
                matriz[i][j] = scanner.nextInt();
            }
        }
        boolean isSimetrica = isSimetrica(matriz);
        if (isSimetrica) {
            System.out.println("Essa matriz é simetrica");
        } else {
            System.out.println("Essa matriz não é simetrica");
        }

        scanner.close();
    }

    static boolean isSimetrica(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j =  i + 1; j < matriz.length; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }
}