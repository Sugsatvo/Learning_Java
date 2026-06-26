import java.util.Scanner;

public class Main {
    public static void main(String[] args){


        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o raio de um circulo: ");
        int raio = scanner.nextInt();

        Circulo circulo = new Circulo(raio);

        double area = circulo.area();

        double circuferencia = circulo.circuferencia();


        System.out.printf("A area desse circulo de raio %d é de %.2f", raio, area);
        System.out.printf("\nA circuferencia desse circulo de raio %d é de %.2f", raio, circuferencia);
        scanner.close();
    }
}
