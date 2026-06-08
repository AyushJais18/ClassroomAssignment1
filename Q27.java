// find even or odd number 

import java.util.Scanner;

public class Q27{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to check if it is even or odd");
        int num = sc.nextInt();
        if (num % 2 == 0){
            System.out.println("Its even number");
        } else {
            System.out.println("Its odd number");
        }
        sc.close();
    }
}