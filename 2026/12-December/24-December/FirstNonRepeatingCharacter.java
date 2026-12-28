
public class FirstNonRepeatingCharacter {

    public static char findFirstNonRepeatingCharacter(String str) {
        boolean[] visited = new boolean[str.length()];

        for (int i = 0; i < str.length(); i++) {
            if (visited[i]) {
                continue;
            }
            int count = 1;

            for (int j = i + 1; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                    visited[j] = true;
                }
            }

            if (count == 1) {
                return str.charAt(i);
            }

        }

        return '-';
    }

    public static void main(String[] args) {
        String str = "swiss";
        System.out.println(findFirstNonRepeatingCharacter(str));
    }
}
