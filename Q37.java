// WAP to calculate electricity bill

import java.util.Scanner;

public class Q37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter electricity units consumed:");
        double units = sc.nextDouble();

        double bill, totalBill;

        if (units <= 50) {
            bill = units * 0.50;
        }
        else if (units <= 150) {
            bill = (50 * 0.50) + ((units - 50) * 0.75);
        }
        else if (units <= 250) {
            bill = (50 * 0.50) + (100 * 0.75)
                    + ((units - 150) * 1.20);
        }
        else {
            bill = (50 * 0.50) + (100 * 0.75)
                    + (100 * 1.20)
                    + ((units - 250) * 1.50);
        }

        // 20% surcharge
        totalBill = bill + (bill * 0.20);

        System.out.println("Electricity Bill = Rs. " + bill);
        System.out.println("Total Bill (with 20% surcharge) = Rs. " + totalBill);

        sc.close();
    }
}