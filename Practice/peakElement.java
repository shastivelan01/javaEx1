package Practice;

public class peakElement {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,4,3,2};
        search(arr);

    }

     static int search(int arr[]) {
        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] > arr[mid]) {
                return mid;
            }
             else {
                s = mid + 1;
            }
        }
        return -1;
    }
}
