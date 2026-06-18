package Practice;

import java.util.Scanner;

public class sundayCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Start day");
        String day = sc.next().toLowerCase();

        System.out.println("Enter Number of days from Start day");
        int totalDay = sc.nextInt();
        sc.close();

        String[] week = {"mon","tue","wed","thu","fri","sat","sun"};

        int startIndex = 0;
        for (int i = 0; i < week.length; i++) {
            if (week[i].equals(day)) {
                startIndex = i;
                break;
            }
        }

        int daysToSunday = 6 - startIndex;
        int count = 0;

        // Check if first Sunday is within total days
        if (daysToSunday < totalDay) {
            count = 1; // first Sunday
            int remainingDays = totalDay - daysToSunday - 1;
            count += remainingDays / 7;
        }

        System.out.println(count);
    }
}
