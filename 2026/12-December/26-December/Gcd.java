public class Gcd {

    public static int calculateGcd(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static void main(String[] args) {
        int a = 12;
        int b = 18;
        int ans=calculateGcd(a, b);
        System.out.println(" gcd " + ans);

    }
}
