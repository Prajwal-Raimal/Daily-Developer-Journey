import java.util.*;

public class FrequencyCount {

    public static void countFrequency(List<Integer> list) {
        if (list == null || list.size() == 0) {
            throw new IllegalArgumentException("List cannot be empty");
        }

        Map<Integer, Integer> map = new LinkedHashMap<>();

        for (int n : list) {
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        for (int num : map.keySet()) {
            System.out.println(num + " = " + map.get(num));
        }
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(10);
        list.add(30);
        list.add(20);
        list.add(10);

        countFrequency(list);

    }
}
