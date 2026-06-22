import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        System.out.println("You are tired of calculating hypotenuse?");
        System.out.println("If yes, you are on the right site ");

        Scanner scanner = new Scanner(System.in);

        System.out.print("\nLets start, What´s the first leg of your triangle: ");
        double cateto1 = scanner.nextDouble();

        System.out.print("\nAnd what´s the second leg: ");
        double cateto2 = scanner.nextDouble();
        scanner.close();

        double hypotenuse = Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));

        System.out.println("The hypotenuse of this triangle is "+ hypotenuse);
    }
}
