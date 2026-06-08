import java.util.Scanner;

public class Q20 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Physics Marks     : ");
        int physics = sc.nextInt();

        System.out.print("Enter Mathematics Marks : ");
        int mathematics = sc.nextInt();

        System.out.print("Enter Chemistry Marks   : ");
        int chemistry = sc.nextInt();

        System.out.print("Enter English Marks     : ");
        int english = sc.nextInt();

        System.out.print("Enter Biology Marks     : ");
        int biology = sc.nextInt();

        // Calculate Total and Percentage
        int totalMarks = physics + mathematics + chemistry + english + biology;
        double percentage = (totalMarks / 500.0) * 100;

        // Determine Division
        String division;

        if (percentage >= 60) {
            division = "1st Division";
        } else if (percentage >= 50) {
            division = "2nd Division";
        } else if (percentage >= 33) {
            division = "3rd Division";
        } else {
            division = "Failed";
        }

        // Print Marksheet
        System.out.println("\n========================================");
        System.out.println("              MARKSHEET                 ");
        System.out.println("========================================");
        System.out.printf("%-15s %10s\n", "Subject", "Marks");
        System.out.println("----------------------------------------");
        System.out.printf("%-15s %10d\n", "Physics", physics);
        System.out.printf("%-15s %10d\n", "Mathematics", mathematics);
        System.out.printf("%-15s %10d\n", "Chemistry", chemistry);
        System.out.printf("%-15s %10d\n", "English", english);
        System.out.printf("%-15s %10d\n", "Biology", biology);
        System.out.println("----------------------------------------");
        System.out.printf("%-15s %10d\n", "Total", totalMarks);
        System.out.printf("%-15s %9.2f%%\n", "Percentage", percentage);
        System.out.printf("%-15s %10s\n", "Division", division);
        System.out.println("========================================");

        sc.close();
    }
}