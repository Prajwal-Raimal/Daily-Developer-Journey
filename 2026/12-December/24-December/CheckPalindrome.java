

public class CheckPalindrome {

    public static boolean isPalindrome(String str) {
        char[] arr=str.toCharArray();
        int left=0;
        int right=arr.length-1;

        while(left < right) {
            if(arr[left] != arr[right]) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
    
    public static void main(String[] args) {
        String str="madaam";
        boolean palindrome=isPalindrome(str);
        System.out.println(palindrome);
    }
}
