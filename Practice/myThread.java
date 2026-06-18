package Practice;

public class myThread {

    public static void main(String[] args) {

        childThread exampleThread = new childThread();
        exampleThread.start(); 
        

        try {
            exampleThread.join();  // ✅ wait for child thread
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        for (int i = 0; i <= 5; i++) {
            
            System.out.println("From Main ------");
        }
    }
}

