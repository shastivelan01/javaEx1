package Practice;

public class StringBuilderExample {
    public static void main(String[] args) {
        int num = 1245567;
        String str = new StringBuilder(String.valueOf(num)).reverse().toString();
        System.out.println(str);
    }
    
}
