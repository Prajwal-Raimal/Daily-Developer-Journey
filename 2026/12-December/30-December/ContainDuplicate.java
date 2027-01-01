import java.util.*;

public class ContainDuplicate {

    public static boolean containsDuplicate(int[] arr) {

        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            if (set.contains(num)) {
                return true;
            } else {
                set.add(num);
            }
        }

        return false;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 2 };
        System.out.println(containsDuplicate(arr));
    }
}
