class A {

    public A(){
        System.out.println("IN A Class");

    }

    public A(int a ){
        System.out.println("parameter constructor in A");
    }

}

class B extends A {

     public B(){
        super(7);
        System.out.println("IN B Class");

    }

    
    public B(int a ){
        System.out.println("parameter constructor in B");
    }


}


public class Hello{
    public static void main(String[] args) {
        new B();
        
    }
}