package Practice;

public class complexSum {
    public static void main(String[] args) {
        
    }

    class Complex {

        int real;
        int img;

        Complex(int r , int i ){
            real = r;
            img = i;

        }

        static Complex add(Complex c1 , Complex c2){
            int realSum = c1.real + c2.real;
            int imgSum  =  c1.img + c2.img;

             return new Complex(realSum, imgSum);
        }
    }
    
}
