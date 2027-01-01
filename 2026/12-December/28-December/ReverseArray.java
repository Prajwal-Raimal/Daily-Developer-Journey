
public class ReverseArray {

    public static void print(int[] arr) {
        for (int n : arr) {
            System.out.print(n + " ");
        }
    }

    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };
        System.out.println("Original Array: ");
        print(arr);
        System.out.println();
        System.out.println("Reverse Array");
        reverse(arr);
        print(arr);

    }
}
