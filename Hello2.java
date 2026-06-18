abstract class Car {
    public abstract void Drive();
    public void Music() {
        System.out.println("Singing....");

    }
}

class Tata extends Car{
    public void Drive(){
        System.out.println("Driving...");
    }

    void Fly(){
        System.out.println("Flying...");
    }
}





public class Hello2 {
    public static void main(String[] args) {

        Tata obj = new Tata();
        obj.Drive();
        obj.Music();
        obj.Fly();
        
    }
    
}
