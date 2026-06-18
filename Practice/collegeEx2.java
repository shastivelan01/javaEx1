package Practice;

public class collegeEx2{

    private int fees = 75000;
    int fine = 5000;
    public static void main(String[] args) {

        collegeEx2 principle = new collegeEx2();
        collegeEx2.Dept Hod = principle.new Dept() ;

        Hod.conductFunction();
    }   

    class Dept{

        public void conductFunction(){
            System.out.println("conduct the function");

            class classBio{
                void studentBio(){
                    System.out.println("I am student from Bio class");
                    System.out.println(fees);
                }
            }
            classBio AccessBio = new classBio();
            AccessBio.studentBio();
        }
    }
    
    
  
}
