package Practice;

import java.util.HashSet;

public class onlyFabInArr {
    public static void main(String[] args) {
    
        int arr[] = {1 ,10, 6 ,8, 13 ,21};
        fibanacci(arr);

    }

    public static void fibanacci(int arr[]){
        int max = Integer.MIN_VALUE;
        for(int n:arr){
            if(n>max){
                max = n;
            }
        }
       
       HashSet<Integer> hash = new HashSet<>();
       int a = 0;
       int b = 1;
       hash.add(a);
       hash.add(b);
       
       while(b<=max){
        int c = a+b;
        hash.add(c);
        a =b ;
        b = c;
       }


          for (int num : arr) {
            if (hash.contains(num)) {
                System.out.print(num + " ");
            }
        }
    }



    
}
