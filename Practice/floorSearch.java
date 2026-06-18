package Practice;

public class floorSearch {
    public static void main(String[] args) {
        int arr[] = {1,3,4,5,14,18,19};
        int target = 15;
        floorSearch f = new floorSearch();
        System.out.println(f.floor(arr,target));
    }

    int floor(int arr[],int target){
        int s = 0;
        int e = arr.length -1 ;

        while(s<=e){
            int mid = s + (e-s)/2; //

            if(target == arr[mid]){
                return arr[mid];
            }
            if(target<arr[mid]){
                e = mid - 1;
            }
            else{
                s = mid +1;
            }
        }
        return arr[e];

    }
}
