
public class FindSecondLargest {

    public static int findArr(int[] arr) {
        int largest = 0;
        int second = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                second = largest;
                largest = arr[i];
            } else if (arr[i] > second && arr[i] != largest) {
                second = largest;
            }
        }

        return second;

    }

    public static void main(String[] args) {
        int[] arr = { 12, 35, 1, 10, 34, 35 };
        int ans = findArr(arr);
        System.out.println(ans);
    }
}
