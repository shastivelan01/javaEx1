class MyError  extends Exception {
    MyError(String error){
        super(error);
    }
}


public class TryCatch {
    public static void main(String[] args) {
        int i = 0;
        int j = 0;

        try{
            j = 18/i;

            if(i==0){      
                throw new MyError("Eror");
            }

        }
        catch(MyError e){
            System.out.println("Cant divide by 0 "+e);

        }
        catch(Exception e){

            System.out.println("something went wrong");

        }
        
        finally{
            System.out.println(j);
        }
        System.out.println(j);
    }
    
}
