package Leetcode;

public class containerWithMostWater {
    public static void main(String[] args) {
        int arr[] = { 8, 6, 2, 5 };
        containerWithMostWater obj = new containerWithMostWater();
        int area = obj.maxArea(arr);
        System.out.println(area);

    }

    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int max = 0;

        while (left < right) {
            int area = Math.min(height[left], height[right]) * (right - left);
            max = Math.max(max, area);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return max;

    }

}
