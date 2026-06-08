//  Write a program to Convert temperature from fahrenheit to celcius.

import java.util.Scanner ;

public class Q19{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter temperature in fahrenheit to convert in celcius");
        double fahrenheit = sc.nextDouble();
        double celsius = (fahrenheit - 32)*5 / 9;
        System.out.println(+ fahrenheit + " " +"Fahrenheit" + "temperature  = " +celsius + " " + "celsius");
    }
}