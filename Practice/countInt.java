package Practice;

public class countInt {
    public static void main(String[] args) {
        
        double num = 21452.35;
        int count=0;
        while(num!=0){
            num /= 10;
            count++; 
        }
        System.out.println(count);

    }
    
}
