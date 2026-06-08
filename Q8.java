//  wap that ask two numbers from user and print greater number among two

import java.util.Scanner;

public class Q8{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the first number");
        int a = sc.nextInt();
        System.out.println("Please enter the second number");
        int b = sc.nextInt();
       
        if (a > b) {
            System.out.println("The largest number is: " + a);
        } else {
            System.out.println("The largest number is: " + b);
        }
        sc.close(); // to close the scanner
    }
}