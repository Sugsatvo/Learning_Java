import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor A: ");
        double a = scanner.nextDouble();

        System.out.print("Digite o valor B: ");
        double b = scanner.nextDouble();

        Soma soma = new Soma();
        Subtracao subtracao = new Subtracao();
        Multiplicacao mul = new Multiplicacao();
        Divisao div = new Divisao();

        System.out.println("A soma desses números é: " + soma.operacao(a, b));
        System.out.println("\nA subtração desses números é: " + subtracao.operacao(a, b));
        System.out.println("\nA multiplicação desses números é: " + mul.operacao(a, b));
        System.out.println("\nA divisão desses números é: " + div.operacao(a, b));
        scanner.close();

    }
}
