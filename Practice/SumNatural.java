package Practice;

import java.util.Scanner;

public class SumNatural {
    public static void main(String[] args) {
        System.out.println("Enter the range of the Number");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        scanner.close();
        int sum = 0 ;
        for(int i=1;i<=num;i++){
            sum +=i;
           
        }
        System.out.println(sum); 



        //while loop 
        int result = 0 ;
        int i  = 0;
        while(i<=num){
        
             result +=i;
             i++;

        }
        System.out.println(result);

        


    }
    
}
