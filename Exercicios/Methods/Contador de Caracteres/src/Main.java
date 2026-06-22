import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Sistema para contar quantas vogais foram digitados");

        System.out.println("Digite uma frase: ");
        String frase = scanner.nextLine();

        int caracteres = contarCaracteres(frase);
        System.out.printf("Nessa frase contém %d vogais", caracteres);


        scanner.close();
    }
    static int contarCaracteres(String frase){
        int vogal = 0;
        String fraseEmLowCase = frase.toLowerCase();
        for (int i = 0; i<frase.length(); i++){
            if(fraseEmLowCase.charAt(i) == 'a' || fraseEmLowCase.charAt(i) == 'e' || fraseEmLowCase.charAt(i) == 'i' || fraseEmLowCase.charAt(i) == 'o' || fraseEmLowCase.charAt(i) == 'u'){
                vogal++;
            }
        }
        return vogal;
    }
}
