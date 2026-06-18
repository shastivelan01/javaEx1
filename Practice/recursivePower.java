package Practice;

public class recursivePower {
    public static void main(String[] args) {
        System.out.println(power(5,2));
    }

    public static int power(int m , int n ){
        if (n!=0){
            return m * power(m, n-1);
        }
        else{
            return 1;
        }
    }
    
}
