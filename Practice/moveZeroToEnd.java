package Practice;

import java.util.Scanner;

class moveZeroToEnd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        sc.close();

        toEnd(arr);

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
            }
    
    }

    static public void toEnd(int arr[]){
        int index = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[index] = arr[i];
                index++;
            }
        }

        while(index < arr.length){
            arr[index] = 0;
            index++;
        }

    }

    
}