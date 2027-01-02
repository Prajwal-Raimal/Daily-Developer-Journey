import java.util.Arrays;

public class Anagram {

    public static boolean checkAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        String sLowerCase = s.toLowerCase();
        String tLowerCase = t.toLowerCase();

        char[] arr1 = sLowerCase.toCharArray();
        char[] arr2 = tLowerCase.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s = "listen";
        String t = "silent";
        boolean ans=checkAnagram(s, t);
        System.out.println(ans);
    }
}
