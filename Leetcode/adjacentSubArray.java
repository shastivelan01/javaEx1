package Leetcode;

import java.util.ArrayList;
import java.util.List;

public class adjacentSubArray {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6};
        int k = 3;
        System.out.println(hasIncreasingSubarrays(arr,k));
    }

   

    public static boolean hasIncreasingSubarrays(int nums[], int k) {
        int n = nums.length;
        if (k <= 1) return n >= 2;        // need two adjacent subarrays of length 1 => need at least 2 elements
        if (n < 2 * k) return false;      // need space for two blocks

        int[] incLen = new int[n];
        incLen[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i+1]) incLen[i] = incLen[i + 1] + 1;
            else incLen[i] = 1;
        }

        for (int a = 0; a <= n - 2 * k; a++) {
            if (incLen[a] >= k && incLen[a + k] >= k) return true;
        }
        return false;
    
}
    
}
