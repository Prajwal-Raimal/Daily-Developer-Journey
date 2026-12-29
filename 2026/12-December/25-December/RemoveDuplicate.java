import java.util.*;

public class RemoveDuplicate {

    public static Set<Integer> removeDuplicate(List<Integer> list) {
        if (list == null || list.size() == 0) {
            throw new IllegalArgumentException("List cannot be emtpy");
        }

        Set<Integer> set = new LinkedHashSet<>();

        for (int n : list) {
            set.add(n);
        }
        return set;
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);
        list.add(20);
        list.add(40);

        System.out.println(removeDuplicate(list));
    }
}
