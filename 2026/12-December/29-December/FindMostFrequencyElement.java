
public class FindMostFrequencyElement {

    public static int findMostFrequentElement(int[] arr) {
        int maxElement = 0;
        int maxCount = 0;

        boolean[] visited = new boolean[arr.length];

        for (int i = 0; i < arr.length; i++) {
            if (visited[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                maxElement = arr[i];
            }

        }

        return maxElement;

    }

    public static void main(String[] args) {

        int[] arr={1,3,2,3,4,3,2,2};
        System.out.println(findMostFrequentElement(arr));
    }
}
