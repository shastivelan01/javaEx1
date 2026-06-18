package Advanced;
import java.util.*;

class ck {
    int counter = 0;

    public synchronized void increment(){
        counter++;
    }
}

class Bake implements Runnable{
    ck count;

    Bake(count counter){
        this.counter = counter;
    }

    public void run(){
    for(int i =0;i<1000;i++){
        count.counter();
    }
}
}

public class Sync {
    public static void main(String args[]){
        ck cake = new ck;
        Thread team1 = new(Bake(cake));
        Thread team2 = new(Bake(cake));

    }
}

