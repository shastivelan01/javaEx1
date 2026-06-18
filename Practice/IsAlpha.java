package Practice;

import java.util.Scanner;

public class IsAlpha {
    public static void main(String[] args) {
        System.out.println("Enter the Alphabet ");
        Scanner scanner = new Scanner(System.in);
        char letter = scanner.next().charAt(0);
        scanner.close();

        if(letter >= 'a'&& letter <= 'z' ||letter >='A'&& letter <= 'Z' ){
            System.out.println("the Given letter is alphabet");
            }
        else{
            System.out.println("The given is not Alphabet");
        }    
    }
    
}
