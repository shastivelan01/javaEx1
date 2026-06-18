package Leetcode;

class Main {
    public static void main(String[] args) {
        String word = "AB";
        System.out.println(titleToNumber(word));
    }

    public static int titleToNumber(String s) {
        int result = 0;
        int power = 1; // 26^0

        for (int i = s.length() - 1; i >= 0; i--) {
            int value = s.charAt(i) - 'A' + 1;
            result += value * power;
            power *= 26;
        }
        return result;
    }
}
