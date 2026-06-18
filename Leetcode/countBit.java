package Leetcode;

public class countBit {
    public static void main(String[] args) {
        int a = 5;
        System.out.println(counter(a));
    }

    public static String counter(int a){
        String binary = "";
        
        while(a > 0){
            binary = (a & 1) + binary;
            a = a >> 1;
        }
        
        return binary;
    }
}