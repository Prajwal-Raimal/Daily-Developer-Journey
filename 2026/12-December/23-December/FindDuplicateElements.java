public class FindDuplicateElements {

    public static void findDuplicates(int[] arr) {
        boolean hasDuplicates = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.println(arr[i]);
                    hasDuplicates = true;
                    break;
                }
            }
        }
        if (!hasDuplicates) {
            System.out.println("No duplicate elements found.");
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 2, 3 };
        System.out.println("Duplicate elements in the array are: ");
        findDuplicates(arr);

    }

}
