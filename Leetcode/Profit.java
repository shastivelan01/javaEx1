package Leetcode;

class Profit{
    public static void main(String args[]){
        int arr[] = {7,1,5,3,6,4};
        System.out.println(maxProfit(arr));
    }
    public static int maxProfit(int[] prices) {
        int minProfit = Integer.MAX_VALUE;
        int maxProfit = 0;
        for(int price: prices){
            if(price<minProfit){
                minProfit = price;
            }
            else{
                int profit = price - minProfit;
                maxProfit = Math.max(maxProfit,profit);
            }
        }
        return maxProfit;
        }
    }

