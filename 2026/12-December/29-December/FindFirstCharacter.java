
public class FindFirstCharacter {

    public static int findFirstCharacter(int[] arr) {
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

            if (count == 1) {
                return arr[i];
            }

        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = { 4, 5, 1, 2, 1, 4, 5 };
        System.out.println(findFirstCharacter(arr));
    }
}
