public class Solution {
    int number ; 
    public static int calculateSum(int number) {
        return number + 10;
        
    }
}

class main {
    public static void main(String args[]){
        Solution num = new Solution();
        System.out.println(num.calculateSum(5));
    }
}

