import java.util.*;

public class SortCharacter {

    public static String sortStringCharacter(String str) {
        StringBuilder sb = new StringBuilder();
        List<Character> list = new ArrayList<>();

        for (char ch : str.toCharArray()) {
            list.add(ch);
        }

        Collections.sort(list);

        for (char ch : list) {
            sb.append(ch);
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        String str = "cccaaa";
        String ans = sortStringCharacter(str);
        System.out.println(ans);
    }
}
