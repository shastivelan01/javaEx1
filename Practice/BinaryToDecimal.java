package Practice;

public class BinaryToDecimal {
    public static void main(String[] args) {
        int binary = 010110;
        int decimal = 0;
        int base = 1;

        while (binary > 0) {
            int lastDigit = binary % 10;
            decimal += lastDigit * base;
            base *= 2;
            binary /=10;
        }
        System.out.println(decimal);
    }

}
