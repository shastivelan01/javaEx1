
public class Runner {
    
    public static void main(String[] args) {

        Runnable obj1 = ()-> {   
        for(int i = 0; i <= 10; i++) {
            System.out.println("Thread A");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    };

    
        Runnable obj2 = ()-> {   
        for(int i = 0; i <= 10; i++) {
            System.out.println("Thread A");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    };
        

        Thread C = new Thread(obj1);
        Thread D  = new Thread(obj2);

        C.start();
        D.start();
        

    }
}
