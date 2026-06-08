import java.util.Scanner;

public class Q23 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age of first person : ");
        int a = sc.nextInt();

        System.out.print("Enter age of second person : ");
        int b = sc.nextInt();

        System.out.print("Enter age of third person : ");
        int c = sc.nextInt();

        // Oldest
        if (a >= b && a >= c) {
            System.out.println("First Person is Oldest");
        }
        else if (b >= a && b >= c) {
            System.out.println("Second Person is Oldest");
        }
        else {
            System.out.println("Third Person is Oldest");
        }

        // Youngest
        if (a <= b && a <= c) {
            System.out.println("First Person is Youngest");
        }
        else if (b <= a && b <= c) {
            System.out.println("Second Person is Youngest");
        }
        else {
            System.out.println("Third Person is Youngest");
        }

        sc.close();
    }
}