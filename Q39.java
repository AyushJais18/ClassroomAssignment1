// WAP to calculate percentage and grade

import java.util.Scanner;

public class Q39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Physics marks:");
        double physics = sc.nextDouble();

        System.out.println("Enter Chemistry marks:");
        double chemistry = sc.nextDouble();

        System.out.println("Enter Biology marks:");
        double biology = sc.nextDouble();

        System.out.println("Enter Mathematics marks:");
        double mathematics = sc.nextDouble();

        System.out.println("Enter Computer marks:");
        double computer = sc.nextDouble();

        double total = physics + chemistry + biology + mathematics + computer;
        double percentage = (total / 500) * 100;

        System.out.println("Percentage = " + percentage + "%");

        if (percentage >= 90) {
            System.out.println("Grade A");
        }
        else if (percentage >= 80) {
            System.out.println("Grade B");
        }
        else if (percentage >= 70) {
            System.out.println("Grade C");
        }
        else if (percentage >= 60) {
            System.out.println("Grade D");
        }
        else if (percentage >= 40) {
            System.out.println("Grade E");
        }
        else {
            System.out.println("Grade F");
        }

        sc.close();
    }
}