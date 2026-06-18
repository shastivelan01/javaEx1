package Leetcode;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

class Solution {
    public static void main(String[] args) {
       int nums[] = {7,6,5,4,3,2,1,9};
       int target =13;
       int result[] = twoSum(nums, target);
       if (result !=null){
        return result; 
       }
       
    }
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement) && map.get(complement) != i) {
                Stack s = new Stack();
                s.push(1);

                Map<Integer,Integer> m = new HashMap<>();
                m.
                return new int[] { i, map.get(complement) };
            }
        }
        // In case there is no solution, return an empty array
        return new int[] {};
    }
}