package Leetcode;

import java.util.Scanner;

public class excelSheetColumn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(numToChar(n));
        sc.close();

    }
    
    public static String numToChar(int n){
        String result = "";
        while(n>0){
            n--;
            int remainder = n%26;
            char letter = (char) ('A'+remainder);
            result = letter + result;
            n/=26;

        }
        return result;
    }
}
