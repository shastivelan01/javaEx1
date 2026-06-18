package Practice;

public class largestInarray {
    public static void main(String[] args) {
        int arr[] = {1,2,6,7,88,9,87,76};
        int largest = arr[0];
        for(int i =0;i<arr.length;i++){
           int digit = arr[i];
            if(digit>largest){
                largest = digit;
    
            }
            
    }
    System.out.println(largest);
}
}
