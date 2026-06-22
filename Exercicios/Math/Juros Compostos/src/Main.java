import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Calculadora de Juros compostos

        Scanner scanner = new Scanner(System.in);

        double years;
        System.out.print("Enter the initial amount: ");
        double initial = scanner.nextDouble();

        System.out.print("Enter the interest rate (%): ");
        double rate = scanner.nextDouble() / 100;

        System.out.print("Will you leave the money saved for months or years? ");
        String time = scanner.next();

        if (time.equalsIgnoreCase("months")){
            System.out.print("How many months? ");
            years = scanner.nextDouble() / 12.0;
        }
        else{
            System.out.print("How many years? ");
            years = scanner.nextDouble();
        }

        double result = initial * Math.pow(1 + rate, years);

        System.out.printf("The final amount after %.1f years, will be %.2f", years, result);
        scanner.close();

    }
}
