// WAP to calculate Profit or Loss

import java.util.Scanner;

public class Q40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Cost Price (CP):");
        double cp = sc.nextDouble();

        System.out.println("Enter Selling Price (SP):");
        double sp = sc.nextDouble();

        if (sp > cp) {
            System.out.println("Profit = " + (sp - cp));
        }
        else if (cp > sp) {
            System.out.println("Loss = " + (cp - sp));
        }
        else {
            System.out.println("No Profit No Loss");
        }

        sc.close();
    }
}