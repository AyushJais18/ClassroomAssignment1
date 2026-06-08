// WAP to calculate bonus amount

import java.util.Scanner;

public class Q45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Salary:");
        double salary = sc.nextDouble();

        System.out.println("Enter Years of Service:");
        int years = sc.nextInt();

        double bonus = 0;

        if (years > 5) {
            bonus = salary * 0.05;
            System.out.println("Bonus Amount = Rs. " + bonus);
        } else {
            System.out.println("No Bonus");
        }

        sc.close();
    }
}