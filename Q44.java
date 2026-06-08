// WAP to calculate total cost with discount

import java.util.Scanner;

public class Q44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter quantity:");
        int quantity = sc.nextInt();

        int pricePerUnit = 100;
        double totalCost = quantity * pricePerUnit;

        if (totalCost > 1000) {
            totalCost = totalCost - (totalCost * 0.10);
            System.out.println("10% Discount Applied");
        }

        System.out.println("Total Cost = Rs. " + totalCost);

        sc.close();
    }
}