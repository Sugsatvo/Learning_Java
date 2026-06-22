import java.util.Scanner;

public class Main {
    public static void main(String[] args){
    double area;
    double width;
    double height;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the width of a retangular: ");
        width = scanner.nextDouble();

        System.out.println("Enter the height of a retangular: ");
        height = scanner.nextDouble();

        scanner.close();

        area = width * height;

        System.out.println("The area of this retangular is "+ area );

    }
}
