

public class BinarySearch {

    public static int findElement(int[] arr, int target) {
        int left=0;
        int right=arr.length-1;

        while(left < right) {
            int mid=arr.length / 2;

            if(arr[mid] == target) {
                return mid;
            }

            else if(arr[mid] < target) {
                left++;
            }

            else {
                right--;
            }
        }

        return -1;
    }
    
    public static void main(String[] args) {
        int[] arr={10,20,30,40,50,60};
        int target=40;
        System.out.println(findElement(arr, target));
    }
}
