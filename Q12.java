// Swapping of two numbers 

import java.util.Scanner;

public class Q12{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter first number a");
        int a = sc.nextInt();
        
        System.out.println("Please enter second number b");
        int b = sc.nextInt();
        System.out.println("before swapping, the first number " + " "  + a + " " + "the second number " + " " + b );
        int temp = a;
        a = b;
        b = temp;
        
        System.out.println("After swapping, the first number is: " + a + " and the second number is: " + b);
        sc.close(); // to close the scanner
    }
}