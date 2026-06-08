// Check if a number is positive or negative using if else 

import java.util.Scanner;

public class Q14{
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number : ");
    int num = sc.nextInt();

    if (num > 0){
        System.out.println("the number is positive!" +num);
    } else {
        System.out.println("the number is negative!" +num);
    }
}
}