// WAP to find the lowest number among four different numbers

import java.util.Scanner;

public class Q30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number");
        int a = sc.nextInt();

        System.out.println("Enter second number");
        int b = sc.nextInt();

        System.out.println("Enter third number");
        int c = sc.nextInt();

        System.out.println("Enter fourth number");
        int d = sc.nextInt();

        if (a < b && a < c && a < d) {
            System.out.println("Lowest number among the four is: " + a);
        } 
        else if (b < a && b < c && b < d) {
            System.out.println("Lowest number among the four is: " + b);
        } 
        else if (c < a && c < b && c < d) {
            System.out.println("Lowest number among the four is: " + c);
        } 
        else {
            System.out.println("Lowest number among the four is: " + d);
        }

        sc.close();
    }
}