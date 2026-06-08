import java.util.Scanner;

public class Q18 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter first number");
        int a = sc.nextInt();

        System.out.println("Please enter second number");
        int b = sc.nextInt();

        if (a == b) {
            System.out.println("Both numbers are equal! " + a + " = " + b);
        } else if (a > b) {
            System.out.println("Both numbers are not equal!");
            System.out.println(a + " is the greater number.");
        } else {
            System.out.println("Both numbers are not equal!");
            System.out.println(b + " is the greater number.");
        }

        sc.close();
    }
}