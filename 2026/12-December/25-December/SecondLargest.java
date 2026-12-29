import java.util.*;

public class SecondLargest {

     public static Integer findSecondLargest(List<Integer> list) {

        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("List cannot be empty");
        }

        Integer largest = null;
        Integer second = null;

        for (int n : list) {

            if (largest == null || n > largest) {
                second = largest;
                largest = n;
            } 
            else if (n != largest && (second == null || n > second)) {
                second = n;
            }
        }

        return second;
    }


    
    public static void main(String[] args) {
        List<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(50);
        list.add(30);
        list.add(50);
        list.add(40);
        System.out.println(findSecondLargest(list));
    }
}
