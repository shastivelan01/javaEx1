import java.util.*;

public class Cake extends Thread {
    public void run(){
    System.out.println("Egg is mixing in bowl " 
        + Thread.currentThread().threadId());

    System.out.println("Flavour is adding " 
        + Thread.currentThread().threadId());

    System.out.println("Cake is baking in oven " 
        + Thread.currentThread().threadId());
}
}

class Baking {
    public static void main(String args[]){
        Cake cake = new Cake();
        cake.start();
    }
}