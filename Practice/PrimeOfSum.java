package Practice;

class PrimeOfSum {

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main(String[] args) {

        int num = 34;
        boolean found = false;

        for (int i = 2; i <= num / 2; i++) {
            if (isPrime(i) && isPrime(num - i)) {
                System.out.println(num + " = " + i + " + " + (num - i));
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Cannot be expressed as sum of two prime numbers");
        }
    }
}
