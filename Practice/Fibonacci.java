package Practice;

public class Fibonacci {
    
    public static void main(String[] args) {
        int n = 10;
        int first = 0;
        int second = 1;
        int next = 0;
        for(int i =1 ; i <= n ; i++){

            System.out.println(first+" ");
            next = first+second;
            first=second;
            second = next;
        }
        System.out.println("the fibonacci series is "+next);
    }
}
