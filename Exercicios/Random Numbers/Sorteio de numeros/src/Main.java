import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){
        int valueMin;
        int valueMax;
        System.out.println("Welcome to the Random Numbers");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the value minimum: ");
        valueMin = scanner.nextInt();

        System.out.print("Enter the value maximum: ");
        valueMax = scanner.nextInt();
        scanner.close();

        if(valueMin>valueMax){
            System.out.println("You cannot set the minimum value higher than maximum value");
        }
        else {
            Random random = new Random();
            int randomNumb = random.nextInt(valueMin, valueMax + 1);

            System.out.println("The random number is: " + randomNumb);
        }
    }
}
