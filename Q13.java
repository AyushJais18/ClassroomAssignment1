// check whether an Alphabet is vowel or consonant 

import java.util.Scanner;

public class Q13{
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Enter an Alphabet below.");
    char alphabet = sc.next().charAt(0);
    alphabet = Character.toLowerCase(alphabet);

    if (alphabet == 'a' || alphabet == 'e' || alphabet == 'i' ||alphabet == 'o' ||alphabet == 'u' ){
        System.out.println("Alphabet is vowel"+ "--> " + alphabet);
    } else {
        System.out.println("Alphabet is consonant");
    }

}
}