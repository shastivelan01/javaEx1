package Practice;

public class avgArr {
    public static void main(String[] args) {
        double[] arr = {32.45,64.56,78,987,23,23,123,89};
        double sum = 0.0;

        for(double num : arr){
            sum +=num;
        }

        double avg = sum / arr.length;
        System.out.println(avg);
    }
    
}
