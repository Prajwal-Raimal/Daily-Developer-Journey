public class CheckPrime {

    public static boolean isPrime(int n) {

        if (n == 0 || n == 1) {
            return false;
        }

        boolean prime = true;

        for (int i = 2; i < Math.sqrt(n); i++) {
            if (n % i == 0) {
                prime = false;
                break;
            }
        }

        if (prime) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        int num = 7;
        boolean ans = isPrime(num);
        if (ans) {
            System.out.println(num + " is a Prime Number");
        } else {
            System.out.println(num + " is not a Prime Number");
        }
    }
}
