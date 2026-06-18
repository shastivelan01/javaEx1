package Practice;

public class collegeExample {
    public static void main(String[] args) {

        collegeExample principle = new collegeExample();
        collegeExample.Dept Hod = principle.new Dept() ;

        Hod.conductFunction();
    }   

    class Dept{

        public void conductFunction(){
            System.out.println("conduct the function");
        }
    }
    
    
  
}
