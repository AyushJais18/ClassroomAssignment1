import java.util.Scanner;

public class Q38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        System.out.println("Enter choice (+, >, =):");
        char choice = sc.next().charAt(0);

        switch (choice) {
            case '+':
                System.out.println("Addition = " + (a + b));
                break;

            case '>':
                if (a > b) {
                    System.out.println(a + " is greater");
                } else if (b > a) {
                    System.out.println(b + " is greater");
                } else {
                    System.out.println("Both numbers are equal");
                }
                break;

            case '=':
                if (a == b) {
                    System.out.println("Both numbers are equal");
                } else {
                    System.out.println("Both numbers are not equal");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}