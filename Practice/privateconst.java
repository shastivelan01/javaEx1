package Practice;

public class privateconst {
    public static void main(String[] args) {
        privateExample.caller();
       
        
    }



    static class privateExample{

        private privateExample(){
            System.out.println("This is private constructor");
        }

       public static void caller(){
        privateExample obj = new privateExample();
       } 
    }
    
}
