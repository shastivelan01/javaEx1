package Practice;

import java.lang.reflect.Array;
import java.util.Arrays;

public class selectionSort {
    public static void main(String[] args) {
        int arr[] = {4,5,6,2,1,-1,0};
        int last = 0;
        for(int i=0;i<arr.length;i++){
            last = arr.length -i -1;
            int gIndex = greatIndex(arr,0,last);
            swap(arr,gIndex,last);
        }
        System.out.println(Arrays.toString(arr));
    }

    public static int greatIndex(int arr[],int start,int end){
        int max = start;
        for(int i=start;i<=end;i++){
            if(arr[max] < arr[i]){
                max = i;
            }
        }
        
        return max;
    }

    public static void swap(int arr[],int start ,int end ){
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
    
}
