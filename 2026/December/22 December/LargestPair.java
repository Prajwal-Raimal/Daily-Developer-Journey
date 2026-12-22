
public class LargestPair {

    public static int findPairLargest(int[] arr) {
        int largest=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++) {
            for(int j=i+1;j<arr.length;j++) {
                int sum=Math.abs(arr[i] - arr[j]);
                largest=Math.max(largest, sum);
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] arr={10,3,25,7,2,18};
        System.out.println(findPairLargest(arr));
    }
}