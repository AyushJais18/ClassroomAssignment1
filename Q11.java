// WAP to find ASCII value of a character .

import java.util.Scanner;

public class Q11{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the character");
        char c = sc.next().charAt(0);
        int ascii = (int) c;
        System.out.println("The ASCII value of the character is: " + ascii);
        sc.close(); // to close the scanner
    }
}