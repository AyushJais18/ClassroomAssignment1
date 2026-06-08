// WAP to print place of service

import java.util.Scanner;

public class Q46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Age:");
        int age = sc.nextInt();

        System.out.println("Enter Sex (M/F):");
        char sex = sc.next().charAt(0);

        System.out.println("Enter Marital Status (Y/N):");
        char maritalStatus = sc.next().charAt(0);

        if (sex == 'F' || sex == 'f') {
            System.out.println("Employee will work in Urban Areas only");
        }
        else if ((sex == 'M' || sex == 'm') && age >= 20 && age <= 40) {
            System.out.println("Employee may work anywhere");
        }
        else if ((sex == 'M' || sex == 'm') && age > 40 && age <= 60) {
            System.out.println("Employee will work in Urban Areas only");
        }
        else {
            System.out.println("ERROR");
        }

        sc.close();
    }
}