package Practice;

public class max {


    public static void main(String[] args) {
        String str = "ababcdea";
        System.out.println(findLongestNonRepeatingSubstring(str));
    }
    
    private static int findLongestNonRepeatingSubstring(String str) {

    int start = 0, maxLen = 0;
    int[] lastSeen = new int[256];

    for(int i = 0; i < str.length(); i++) {

        char ch = str.charAt(i);

        if(lastSeen[ch] > start){
            start = lastSeen[ch];
        }

        lastSeen[ch] = i + 1;
        maxLen = Math.max(maxLen, i + 1 - start);
    }

    return maxLen;
}

}
