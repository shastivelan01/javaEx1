interface A{
  void show();
}

interface X {
    void display();
}

class B implements A,X{
    public void show(){
        System.out.println("in the show of A");
    }
    public void display(){
        System.out.println("int the display of X");
    }
}



public class Hello5 {
    public static void main(String[] args) {
       A obj1 = new B();
       obj1.show(); 

       X obj2 = new B();
       obj2.display();
    }
}
