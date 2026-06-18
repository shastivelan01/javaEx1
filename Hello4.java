abstract class Computer{
    abstract protected void code();
} 

class Laptop extends Computer {
   protected void code(){
        System.out.println("in the Laptop");
    }
}

class Desktop extends Computer {
   protected void code(){
        System.out.println("in the Desktop");
    }    

}

class Developer{
    public void devApp(Computer obj){
        obj.code();

    }
}



public class Hello4 {
 public static void main(String[] args) {

    Developer man = new Developer();
    Computer laptop = new Laptop();

    man.devApp(laptop);

    
 }   

}
