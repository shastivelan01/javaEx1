package Practice;

public class highestSubString {
    public static void main(String[] args) {
        String s = "aaabbbabb";
        s.toLowerCase();
        int L = 3;
        int max = 0;
        int countA =0;
        for(int i=0;i<s.length();i+=L){
            for(int j=i;j<i+L && j<s.length();j++){
                if(s.charAt(j)=='a'){
                    countA++;
                }
            }
            max = Math.max(max,countA);
        }
        System.out.println(countA);
    }
}
