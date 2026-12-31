public class Palindrome {

    public static boolean isPalindrome(int n) {
        int temp = n;
        int rev = 0;

        while (n != 0) {
            int lastDigit = n % 10;
            rev = (rev * 10) + lastDigit;
            n = n / 10;
        }

        if (temp == rev) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        int n = 121;
        boolean ans = isPalindrome(n);

        if (ans) {
            System.out.println(n + " is a Palindrome Number");
        } else {
            System.out.println(n + "is not a Palindrome Number");
        }
    }

}
