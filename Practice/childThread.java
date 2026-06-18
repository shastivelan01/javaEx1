package Practice;

class childThread extends Thread {
   

    public void run(){
        for(int i=0;i<=5;i++){
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            System.out.println("from childThread ");
        }
    }
}