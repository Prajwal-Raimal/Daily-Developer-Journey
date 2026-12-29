import java.util.*;

public class MergeTwoList {

   public static List<Integer> mergeTwoList(
            List<Integer> list1, List<Integer> list2) {

        if (list1 == null || list2 == null) {
            throw new IllegalArgumentException("Lists cannot be null");
        }

        List<Integer> newList = new ArrayList<>();

        for (int n : list1) {
            newList.add(n);
        }

        for (int n : list2) {
            newList.add(n);
        }

        Collections.sort(newList);

        return newList;
    }

    public static void main(String[] args) {

        List<Integer> list1 = Arrays.asList(10, 20, 30);
        List<Integer> list2 = Arrays.asList(40, 50, 60);

        List<Integer> ans = mergeTwoList(list1, list2);

        System.out.println(ans);
    }
}
