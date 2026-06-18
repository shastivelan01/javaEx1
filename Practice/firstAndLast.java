package Practice;

public class firstAndLast {
    public static void main(String[] args) {
        int arr[] = {2,3,5,7,7,7,7,8,9};
        int target = 7;
        int ans[] = {-1,-1};
        int start = search(arr, target, true);
        int end = search(arr, target, false);
        ans[0] = start;
        ans[1] = end;
        System.out.println(ans[0]+" "+ans[1]);
    }

    static int search(int arr[], int target,boolean startIndex){
        int ans = -1;
        int s = 0;
        int e = arr.length-1;
        while(s<=e){
            int mid = s+(e-s)/2;

            if(target<arr[mid]){
                e = mid - 1;
            }
            else if(target>arr[mid]){
                s = mid + 1;
            }
            else{
                ans = mid;
                if(startIndex){
                    e =mid -1;
                }
                else{
                    s = mid+1;
                }
            }
        }
        return ans;
    }
    
}
