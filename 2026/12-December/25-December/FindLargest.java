import java.util.*;

public class FindLargest {

    public static int largestNumber(List<Integer> list) {

        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List cannot be empty");
        }

        int largest = Integer.MIN_VALUE;

        for (int n : list) {
            if (n > largest) {
                largest = n;
            }
        }

        return largest;
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(100);
        list.add(75);
        list.add(250);
        list.add(1);
        list.add(150);

        int ans = largestNumber(list);
        System.out.println("Largest Number is " + ans);
    }

}
