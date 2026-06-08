// wap to print average of given five subjects marks of student and check if average >=40  print Pass else print Fail

import java.util.Scanner;

public class Q6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter your marks for mathematics");
        int mathematics = sc.nextInt();
        System.out.println("Please Enter your marks for physics");
        int physics = sc.nextInt();
        System.out.println("Please Enter your marks for chemistry");
        int chemistry = sc.nextInt();
        System.out.println("Please Enter your marks for biology");
        int biology = sc.nextInt();
        System.out.println("Please Enter your marks for english");
        int english = sc.nextInt();
        int total = mathematics + physics + chemistry + biology + english;
        int average = total / 5;
        System.out.println("Your average marks are: " + average);   
        if (average >= 40) {
            System.out.println("You are passed");
        } else {
            System.out.println("You are failed");
        }
        sc.close(); // to close the scanner
    }
}