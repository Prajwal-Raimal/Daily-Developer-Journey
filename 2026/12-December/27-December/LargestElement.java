
public class LargestElement {

    public static int findLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        int[] arr = { 10, 25, 7, 45, 18 };

        int res = findLargest(arr);
        System.out.println(res);

    }
}
