import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        System.out.println("Sistema para fechar nota");

        System.out.print("Digite a nota da prova: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a nota de participação: ");
        double nota2 = scanner.nextDouble();

        System.out.print("Digite a nota da atividade avaliativa: ");
        double nota3 = scanner.nextDouble();

        double media = valorMedia(nota1, nota2, nota3);

        if (isAprovado(media)){
            System.out.println("Você foi aprovado!!");
            System.out.println("Com uma media de "+ media);
        }
        else {
            System.out.println("Você foi reprovado");
            System.out.println("Com uma media de "+ media);
        }
        scanner.close();
    }
    static double valorMedia(double nota1, double nota2, double nota3){
        return (nota1 + nota2 + nota3) / 3;
    }
    static boolean isAprovado(double media){
        return media >= 5;
    }
}
