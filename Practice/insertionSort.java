package Practice;

import java.util.Arrays;
import java.util.Scanner;
public class insertionSort {
    public static void main(String[] args) {
        System.out.println("Enter the length of arr");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int array:arr){
            arr[array] = sc.nextInt();
        }
        sc.close();

        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(arr[j]<arr[j-1]){
                    swap(arr,j,j-1);
                }
                else break;
            }    
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void swap(int arr[],int start ,int end){
        int  temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
    }
}
