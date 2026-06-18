package Practice;

public class DecimalToBinary {
    public static void main(String[] args) {
        int decimal = 45;
        String binary = "";
    

        while(decimal > 0){
        
          binary += (decimal%2);
          decimal /= 2;
        }
        System.out.println(binary);
    }
    
}
