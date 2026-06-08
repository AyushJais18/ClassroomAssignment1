import java.util.Scanner;

public class Q28 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character : ");
        char letter = sc.next().charAt(0);

        letter = Character.toLowerCase(letter);

        switch (letter) {

            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("It is a Vowel");
                break;

            default:
                System.out.println("It is not a Vowel");
        }

        sc.close();
    }
}