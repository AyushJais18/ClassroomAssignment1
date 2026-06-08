// wap to ask product name and price of product from user and calculate discount i.e if price > 2000 then discount is 10 percent of price
// else discount is 7 % of price and print the product name, price, discount and price after discount

import java.util.Scanner;

public class Q9{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the product name");
        String productName = sc.nextLine();
        System.out.println("Please enter the price of the product");
        int price = sc.nextInt();
        int discount;
        if (price > 2000) {
            discount = price * 10 / 100;
            System.out.println("10% discount on " + productName + " is: " + discount);
            System.out.println("The price after discount is: " + (price - discount));
        } else {
            discount = price * 7 / 100;
            System.out.println("7% discount on " + productName + " is: " + discount);
            System.out.println("The price after discount is: " + (price - discount));
        }
        sc.close(); // to close the scanner
    }
}