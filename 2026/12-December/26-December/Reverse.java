

public class Reverse {

    public static int reverseNumber(int n) {
        int rev=0;
        int temp=n;

        while(n != 0) {
            int digit=n % 10;
            rev=(rev * 10) + digit;
            n=n/10;
        }

        return rev;
    }

    
    public static void main(String[] args) {
        int n=121;
        System.out.println(reverseNumber(n));
    }

}
