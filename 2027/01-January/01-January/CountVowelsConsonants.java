
public class CountVowelsConsonants {

    public static void countVowelsConsonants(String str) {

        int vowels = 0;
        int consonants = 0;
        
        for (char ch : str.toCharArray()) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else if ((ch != 'a' || ch != 'e' || ch != 'i' || ch != 'o' || ch != 'u') && (ch != ' ')) {
                consonants++;
            }
        }

        System.out.println("Vowels          : " + vowels);
        System.out.println("Consonants      : " + consonants);
    }

    public static void main(String[] args) {
        String str = "hello world";
        countVowelsConsonants(str);
    }

}
