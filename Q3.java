// wap to check from three given number that whether a number is greater than or equal to 20 and less than other numbers .print appropriate message .

import java.util.Scanner;

public class Q3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter 3 numbers");
        System.out.println("Enter the number a");
        int a = sc.nextInt();
        System.out.println("Enter the number b");
        int b = sc.nextInt();
        System.out.println("Enter the number c");
        int c = sc.nextInt();
        if (a >= 20 && a < b && a < c) {
            System.out.println("The number" + " " + a + " " + "is greater than or equal to 20 and less than other numbers");
        } else if (b >= 20 && b < a && b < c) {
            System.out.println("The number" + " " + b + " " + "is greater than or equal to 20 and less than other numbers");
        } else if (c >= 20 && c < a && c < b) {
            System.out.println("The number" + " " + c + " " + "is greater than or equal to 20 and less than other numbers");
        } else {
            System.out.println("None of the numbers is greater than or equal to 20 and less than other numbers");
        }
        sc.close(); // to close the scanner 
    }}  