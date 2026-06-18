package Practice;

public class countNumber {
    public static void main(String[] args) {
        
        int arr[] = {7,4,8,2,9};
        int count = 0;
        int max = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
          if(arr[i]>max){
            max = arr[i];
            count++;
          }
        }
        System.out.println(count);
       
    }
    
}
