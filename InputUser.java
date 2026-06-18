import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner ;


public class InputUser {
    public static void main(String[] args) {
      Scanner reader = new Scanner(System.in); 
      System.out.println("Enter Your Number");
      int number = reader.nextInt();
      System.out.println("You Entered "+ number); 
      reader.close();

    Buffer buff = new Buffer();
    buff.Reading();
      
    }
    
}

class Buffer {

   public void Reading() {
        System.out.println("Enter the Number to read"); 
        InputStreamReader in = new InputStreamReader(System.in); 
        BufferedReader read = new BufferedReader(in);
        try{
            int study = Integer.parseInt(read.readLine());
            System.out.println("you Enterd "+ study );
        }
        catch( Exception error){
            System.out.println("Unexcepetd error happened "+ error);
        }
        


   }
   
   

}
