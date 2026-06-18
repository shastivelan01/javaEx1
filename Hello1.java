class A{
    public void show1(){
        System.out.println("In the A");
    }
} 

class B  extends A{
    
     public void show2(){
        System.out.println("In the B");
    }

}

public class Hello1 {
    public static void main(String[] args) {
        
        A obj1 =  new B();
        obj1.show1();

        B obj2 = (B) obj1;
        obj2.show2();


        int num = 7;
        Integer num1 = num;
        System.out.println(num1);

        String str = "129";
        int num2 = Integer.parseInt(str);
        System.out.println(num2);
    
}}
