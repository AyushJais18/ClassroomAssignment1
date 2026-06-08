// program to convert days into month , weeks and day

import java.util.Scanner;

public class Q17 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of days:");
        int totaldays = sc.nextInt();

        int years = totaldays / 365;
        int remainingdays = totaldays % 365;

        int months = remainingdays / 30;
        remainingdays = remainingdays % 30;

        int weeks = remainingdays / 7;
        int days = remainingdays % 7;

        System.out.println("\n===== RESULT =====");
        System.out.println("Years  : " + years);
        System.out.println("Months : " + months);
        System.out.println("Weeks  : " + weeks);
        System.out.println("Days   : " + days);

        sc.close();
    }
}