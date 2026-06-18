package Practice;

public class RecursionNaturalSum {

    public static int SumNatural(int n ){
       if (n != 0){
        return n + SumNatural(n-1);
       }
       else{

        return n;
       }
    

    }

    public static void main(String[] args) {
        int num = 12;
        System.out.println(SumNatural(num));
    }
    
}
