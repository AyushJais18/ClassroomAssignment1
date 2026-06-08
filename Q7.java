// WAP to ask name ,age and salary of an employee and print on console.

import java.util.Scanner;

public class Q7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the name of the employee");
        String name = sc.nextLine();
        System.out.println("Please enter the age of the employee");
        int age = sc.nextInt();
        System.out.println("Please enter the salary of the employee");
        float salary = sc.nextFloat();

        System.out.println("\n------------- employee details -------------------");
        System.out.println("Name: " + name + "\nAge: " + age + "\nSalary: " + salary);  
        sc.close(); // to close the scanner
    }
}