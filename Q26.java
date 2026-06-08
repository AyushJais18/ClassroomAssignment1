import java.util.Scanner;

public class Q26 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Cost Price of Bike : ");
        double costPrice = sc.nextDouble();

        double tax;

        if (costPrice > 100000) {
            tax = costPrice * 15 / 100.0;
        }
        else if (costPrice > 50000) {
            tax = costPrice * 10 / 100.0;
        }
        else {
            tax = costPrice * 5 / 100.0;
        }

        System.out.println("Road Tax : ₹" + tax);
        System.out.println("Total Amount : ₹" + (costPrice + tax));

        sc.close();
    }
}