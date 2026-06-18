package Practice;

import java.util.Scanner;

public class Gcd {
    public static void main(String[] args) {
        System.out.println("Enter the Numbers ");
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        scanner.close();

        System.out.println("The GCD of " + num1 + " and " + num2 + " is " + gcd(num1, num2));

        System.out.println("LCM of the Given Numbers");
        int GCD = gcd(num1, num2);
        int LCM = num1*num2/GCD ;
        System.out.println(LCM);
    }

    public static int gcd(int num1, int num2) {
        while (num2 != 0) {
            int temp = num2;
            num2 = num1 % num2;
            num1 = temp;
        }
        return num1;
    }
}