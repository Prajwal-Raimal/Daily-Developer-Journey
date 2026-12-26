
public class FindMissingNumber {

    public static int findMissing(int[] arr, int n) {

        int totalSum = n * (n + 1) / 2;
        int arrSum = 0;

        for (int i = 0; i < arr.length; i++) {
            arrSum = arrSum + arr[i];
        }

        return totalSum - arrSum;
    }

    public static void main(String[] args) {
        int[] arr = { 3, 0, 1 };
        int n = 3;
        int ans = findMissing(arr, n);
        System.out.println(ans);
    }
}
