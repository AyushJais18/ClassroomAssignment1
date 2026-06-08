// WAP to check whether a student is allowed to sit in exam or not

import java.util.Scanner;

public class Q47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of classes held:");
        int held = sc.nextInt();

        System.out.println("Enter number of classes attended:");
        int attended = sc.nextInt();

        double attendance = (attended * 100.0) / held;

        System.out.println("Attendance Percentage = " + attendance + "%");

        if (attendance >= 75) {
            System.out.println("Student is allowed to sit in exam");
        } else {
            System.out.println("Student is not allowed to sit in exam");
        }

        sc.close();
    }
}