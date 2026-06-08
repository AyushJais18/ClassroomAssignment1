// Java program to check whether a triangle is valid or not

import java.util.Scanner;

public class Q42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first angle:");
        int a = sc.nextInt();

        System.out.println("Enter second angle:");
        int b = sc.nextInt();

        System.out.println("Enter third angle:");
        int c = sc.nextInt();

        if (a + b + c == 180) {
            System.out.println("Triangle is Valid");
        } else {
            System.out.println("Triangle is Not Valid");
        }

        sc.close();
    }
}