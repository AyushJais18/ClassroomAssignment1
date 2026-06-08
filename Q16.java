import java.util.Scanner;

public class Q16 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter height in feet: ");
        int feet = sc.nextInt();

        System.out.print("Enter height in inches: ");
        int inch = sc.nextInt();

        int totalInches = feet * 12 + inch;
        double cm = totalInches * 2.54;

        System.out.println("\n===== HEIGHT DETAILS =====");
        System.out.println("Height : " + feet + "' " + inch + "\"");
        System.out.println("CM     : " + cm + " cm");

        sc.close();
    }
}