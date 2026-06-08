// WAP to find greater among two numbers

import java.util.Scanner;

public class Q32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number");
        int a = sc.nextInt();

        System.out.println("Enter second number");
        int b = sc.nextInt();

        if (a > b) {
            System.out.println(a + " is greater");
        } 
        else if (b > a) {
            System.out.println(b + " is greater");
        } 
        else {
            System.out.println("Both numbers are equal");
        }

        sc.close();
    }
}