package Practice;

public class ceilSearch {
       
    public static void main(String[] args) {
        char arr[] = {'a','b','D','d','e'};
        char target = 'c';
        System.out.print(ceiling(arr, target));
    }

    static char ceiling(char arr[], char target) {
        int s = 0;
        int e = arr.length - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;

            if (arr[mid] == target) {
                return arr[mid];
            }

            if (target < arr[mid]) {
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return arr[s];
        

    }
    
}
