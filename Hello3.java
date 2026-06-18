interface A{
    int a = 10 ;
    String area = "chennai";

    void show();
    void display();


}

class B implements A{
    public void show(){
        System.out.println("..in the show");
    }

       public void display(){
        System.out.println("..in the show");
    }

    }
 
 abstract class c {
    abstract void show1();
    
    abstract void display1();
 } 

 class D extends c{
    void show1(){
        System.out.println("..in the show1");
    }

       void display1(){
        System.out.println("..in the display1");
    }
 }


public class Hello3 {
    public static void main(String[] args) {
     
     A obj = new B();  
     
     obj.show();

     c obj2 = new D();
        obj2.show1();


    
    }
    
}
