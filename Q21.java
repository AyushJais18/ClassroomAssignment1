//Take values of length and breadth of a rectangle from user and check if it is square or not.

import java.util.Scanner;

public class Q21 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Length : ");
        double length = sc.nextDouble();

        System.out.print("Enter Breadth : ");
        double breadth = sc.nextDouble();

        if (length == breadth) {
            System.out.println("It is a Square");
        } else {
            System.out.println("It is a Rectangle");
        }

        sc.close();
    }
}