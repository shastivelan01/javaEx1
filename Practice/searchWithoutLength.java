package Practice;

public class searchWithoutLength {
    public static void main(String[] args) {
        int arr[] = {4,12,23,33,44,45,46,56,57,67,89};
        int target = 57;
        System.out.println(ans(arr,target));
    }

    static int ans (int arr[],int target){
        int start = 0 ;
        int end = 1;

        while(target> arr[end]){
            int temp = end+1;
            end = end+(end-start +1)*2;
            start = temp;
        }
    return (search(arr,target,start,end)); 

    }
    
    static int search(int arr[], int target,int s , int e){
        
        while(s<=e){
            int mid = s+(e-s)/2;

            if(target<arr[mid]){
                e = mid - 1;
            }
            else if(target>arr[mid]){
                s = mid + 1;
            }
            else return mid;
            
        }
        return -1;
    }

    
}
