import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Crie uma matriz int[][] 3x3 e
        // preencha ela pedindo os 9 valores ao usuário (linha por linha, com Scanner).feito
        //a soma de cada uma das 3 linhas feito
        //a soma de cada uma das 3 colunas feito
        //a soma da diagonal principal (de cima-esquerda a baixo-direita) feito
        //a soma da diagonal secundária (de cima-direita a baixo-esquerda) feito

        int[][] matriz;
        matriz = new int[3][3];

        Scanner scanner = new Scanner(System.in);

        for(int[] row : matriz){
            for (int i = 0; i < matriz.length; i++){
                System.out.print("Escreva os valores das linhas do quadrado, em ordem: ");
                row[i] = scanner.nextInt();
            }
        }
        boolean somaDasLinhas = somaDasLinhas(matriz);
        boolean somaDasColunas = somaDasColunas(matriz);
        boolean somaDaDiagonalLeft = somaDaDiagonalLeft(matriz);
        boolean somaDaDiagonalRight = somaDaDiagonalRight(matriz);
        boolean quadradoMagico = somaDasLinhas && somaDaDiagonalLeft && somaDaDiagonalRight && somaDasColunas;

        if (quadradoMagico){
            System.out.println("Esse é um quadrado magico!!");
        }
        else{
            if (!somaDasLinhas){
                System.out.println("Esse não é um quadrado magico pois a soma das linhas não é igual a 15");
            } else if (!somaDasColunas) {
                System.out.println("Esse não é um quadrado magico pois a soma das colunas não é igual a 15");
            } else if (!somaDaDiagonalLeft) {
                System.out.println("Esse não é um quadrado magico pois a soma da diagonal da esquerda não é igual a 15");
            }
            else if(!somaDaDiagonalRight){
                System.out.println("Esse não é um quadrado magico pois a soma da diagonal da direita não é igual a 15");
            }
        }
        scanner.close();
    }
    static boolean somaDasLinhas(int[][] matriz){
        int somaDaLinha;
        somaDaLinha = matriz[0][0] + matriz[0][1] + matriz[0][2];
        return somaDaLinha == matriz[1][0] + matriz[1][1] + matriz[1][2] && somaDaLinha == matriz[2][0] + matriz[2][1] + matriz[2][2];

    }
    static boolean somaDasColunas(int[][] matriz){
        int somaDasColunas;
        somaDasColunas = matriz[0][0] + matriz[1][0] + matriz[2][0];
        return somaDasColunas == matriz[0][1] + matriz[1][1] + matriz[2][1] && somaDasColunas == matriz[0][2] + matriz[1][2] + matriz[2][2];
    }
    static boolean somaDaDiagonalLeft(int[][] matriz){
        return matriz[0][0] + matriz[1][1] + matriz[2][2] == matriz[0][0] + matriz[0][1] + matriz[0][2];
    }
    static boolean somaDaDiagonalRight(int[][] matriz){
        return matriz[0][2] + matriz[1][1] + matriz[2][0] == matriz[0][0] + matriz[0][1] + matriz[0][2];
    }
}
