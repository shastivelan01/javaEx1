package Practice;

public class countRotation {
    public static void main(String[] args) {
         int arr[] = {4,5,6,7,0,1,2};
        System.out.println(search(arr));
        
    }


      static int search(int arr[]){
        
        int s = 0;
        int e = arr.length -1 ;
        while(s<=e){
            int mid = s + (e-s)/2;
            
                if(mid>=arr[s]&& arr[mid] > arr[mid+1]){
                    return mid;
                }
                
          
                if(e > arr[mid] && arr[s] <=arr[e]){
                    s = mid + 1;
                }
                else  e = mid -1;
                
        }
        return -1;
    }
}
