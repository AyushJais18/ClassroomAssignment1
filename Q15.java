// WAP for swapping two numbers without using third variable

import java.util.Scanner;

public class Q15{
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("Please Enter the first number");
    int a = sc.nextInt();
    System.out.println("Please Enter the Second number");
    int b = sc.nextInt();
    System.out.println("Before Swapping, the first number is a =" + a + "and the second number is b = " + b);
    a = a + b;
    b = a - b;
    a = a - b;

    System.out.println("After Swapping, first number is a =" + a + "and the second number is b =" +b);

    sc.close();
    
}
}