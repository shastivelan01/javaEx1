package Practice;

public class stdDeviation {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6,7,85,23,13,43,6};
        int length = arr.length;
        int sum = 0;
        for(int i=0;i<length;i++){
            sum +=arr[i];
        }
        System.out.println(sum);
        int mean = sum /length;
        System.out.println(mean);

        double varience = 0;
        for(int i =0 ; i<length;i++){
            varience += (mean - arr[i])*2;
             System.out.println(varience);
        }
        System.out.println(varience);
        double sigma = Math.sqrt(varience);
        System.out.println(sigma);
    }
    
    
}
