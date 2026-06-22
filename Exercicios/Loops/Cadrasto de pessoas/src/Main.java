import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        int masc = 0;
        int femi = 0;

        Scanner scanner = new Scanner(System.in);

        for (int i=0; i<10;i++){

            System.out.println("Digite seu nome: ");
            String name = scanner.next();

            System.out.printf("%s, poderia digitar seu sexo (M ou F): ", name);
            String sexo = scanner.next();

            if (sexo.equalsIgnoreCase("M")){
                masc++;
            }
            else{
                femi++;
            }

        }
            System.out.printf("De 10 pessoas entrevistadas, %d são do genero masculino e %d são do genero feminino", masc, femi );
            scanner.close();
    }
}
