package Practice;

public class binarySearchex1 {
    public static void main(String[] args) {
        int arr[] = {2,3,4,5,6,7,8,33,45,67,88};
        int target = 8;
        System.out.print(search(arr, target));
    }

    static int search(int arr[], int target) {
        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] == target) {
                return mid;
            }

            if (target < arr[mid]) {
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return -1;
    }
}
