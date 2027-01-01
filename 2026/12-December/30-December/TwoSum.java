
public class TwoSum {

    public static int[] findTwoSum(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                if (sum == target) {
                    return new int[] { i, j };
                }
            }

        }

        return new int[] { -1, -1 };
    }

    public static void main(String[] args) {
        int[] arr = { 2, 7, 11, 15 };
        int target = 9;
        int[] ans = findTwoSum(arr, target);
        for (int n : ans) {
            System.out.print(n + " ");
        }

    }
}
