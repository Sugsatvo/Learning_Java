import java.util.Scanner;

public class Main {
    public static void main() {

        Scanner scanner = new Scanner(System.in);

        String[] nomes;
        System.out.print("Digite quantos nomes vão ter dentro do array: ");
        int size = scanner.nextInt();

        nomes = new String[size];

        for (int i = 0; i < size; i++) {

            System.out.print("Digite o primeiro nome: ");
            nomes[i] = scanner.next();

        }

        System.out.printf("Desses %d nomes digitados, %d tem mais que 5 letras", size, cincoLetrasMais(nomes));

        scanner.close();
    }
    static int cincoLetrasMais(String...  nomes){

        int cincoLetrasMais = 0;
        for (String name : nomes){
            if (name.length()>5){
                cincoLetrasMais++;
            }
        }
        return cincoLetrasMais;
    }
}
