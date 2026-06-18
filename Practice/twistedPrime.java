package Practice;

public class twistedPrime {
    public static void main(String[] args) {
        int n = 23;
        if(prime(n)&&prime(reverse(n))){
            System.out.println("it is twisted number");
        }
        else{
            System.out.println("not prime");
        }

    }

    public static int reverse(int n){
        int rev = 0;
        while(n>0){
            int digit = n %10;
            System.out.println(digit);
            rev = rev*10 + digit;
            System.out.println(rev);
            n/=10;
            System.out.println(n);
        }
        return rev;
    }

    public static boolean prime(int n){
        if (n<=1 )return false;
        if (n%2==0) return false;
        if (n==2) return true;

        for(int i=3;i*i<=n;i+=2){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    
}
