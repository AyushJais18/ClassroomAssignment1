// wap to calculate bonus for sales person .if sales is greater than or equal to 10000 then bonus is 20% of sales otherwise no bonus .

import java.util.Scanner;

public class Q4{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Sales of a person ");
        int sales = sc.nextInt();
        if (sales >=10000 ) {
            int bonus = (sales/100)*20;
            System.out.println("20% bonus on sales is: " + bonus);
        } else {
            System.out.println("No bonus on sales");        
        }
        sc.close(); // to close the scanner 
    }
}