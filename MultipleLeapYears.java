import java.util.Scanner;

public class MultipleLeapYears {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter start year: ");
        int start = sc.nextInt();
        System.out.print("Enter end year: ");
        int end = sc.nextInt();
        
        if (start > end) {
            System.out.println("Start year must be less than end year!");
            return;
        }
        
        System.out.println("\nLeap years between " + start + " and " + end + ":");
        System.out.println("Year\tStatus\tDays in Feb\tDays in Year");
        System.out.println("----\t------\t-----------\t------------");
        
        int leapCount = 0;
       
        for (int year = start; year <= end; year++) {
            boolean isLeap = isLeapYear(year);
            if (isLeap) leapCount++;
            
            System.out.printf("%d\t%s\t%d\t\t%d\n",
                year,
                isLeap ? "Leap" : "Regular",
                isLeap ? 29 : 28,
                isLeap ? 366 : 365
            );
        }
        
        System.out.println("\nTotal leap years: " + leapCount);
        System.out.println("Total regular years: " + ((end - start + 1) - leapCount));
        System.out.printf("Percentage of leap years: %.2f%%\n",
            (leapCount * 100.0) / (end - start + 1));
    }
    
    public static boolean isLeapYear(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
    
}