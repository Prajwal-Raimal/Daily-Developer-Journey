
public class ArmStrong {

    public static boolean isArmStrong(int n) {
        int sum = 0;
        int temp = n;

        while (n != 0) {
            int fact = 1;
            int lastDigit = n % 10;
            fact = lastDigit * lastDigit * lastDigit;
            sum = sum + fact;
            n = n / 10;
        }

        System.out.println(temp);
        System.out.println(sum);

        if (temp == sum) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        int num = 153;
        boolean ans = isArmStrong(num);
        System.out.println(ans);
    }
}