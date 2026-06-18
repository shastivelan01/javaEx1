class A extends Thread {

    public void run() {   // ✅ must be run()
        for(int i = 0; i <= 10; i++) {
            System.out.println("Thread A");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class B extends Thread {

    public void run() {   // ✅ must be run()
        for(int i = 0; i <= 10; i++) {
            System.out.println("Thread B");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Thread1 {
    public static void main(String[] args) {

        A obj1 = new A();
        B obj2 = new B();

        obj1.start();
        obj2.start();
    }
}
