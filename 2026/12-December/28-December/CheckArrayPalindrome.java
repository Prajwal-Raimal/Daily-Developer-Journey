
public class CheckArrayPalindrome {

    public static boolean isPalindrome(int[] arr) {
        boolean palidrome = true;
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            if (arr[left] != arr[right]) {
                palidrome = false;
                return palidrome;
            }

            left++;
            right--;
        }

        return palidrome;
    }

    public static void main(String[] args) {
        int[] arr={1, 2, 3, 2, 1};
        boolean ans=isPalindrome(arr);
        System.out.println(ans);
    }
}
