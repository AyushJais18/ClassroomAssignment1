// Program to perform arithmetic operation using switch case
import java.util.Scanner;

public class Q29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number");
        int a = sc.nextInt();

        System.out.println("Enter Second Number");
        int b = sc.nextInt();

        System.out.println("Choose Arithmetic Operation");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Modulus");

        int operation = sc.nextInt();

        switch (operation) {
            case 1:
                System.out.println("Addition of " + a + " + " + b + " = " + (a + b));
                break;

            case 2:
                System.out.println("Subtraction of " + a + " - " + b + " = " + (a - b));
                break;

            case 3:
                System.out.println("Multiplication of " + a + " * " + b + " = " + (a * b));
                break;

            case 4:
                System.out.println("Division of " + a + " / " + b + " = " + (a / b));
                break;

            case 5:
                System.out.println("Modulus of " + a + " % " + b + " = " + (a % b));
                break;

            default:
                System.out.println("Invalid Operation");
        }

        sc.close();
    }
}